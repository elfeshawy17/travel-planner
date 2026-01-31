import { HttpClient, HttpErrorResponse, HttpHandlerFn, HttpInterceptorFn, HttpRequest } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../auth/authService';
import { BehaviorSubject, catchError, filter, switchMap, take, throwError } from 'rxjs';
import { ApiConfiguration } from '../api/api-configuration';
import { refresh } from './../api/fn/auth-controller/refresh';


let isRefreshing = false;
const refreshTokenSubject: BehaviorSubject<string | null> = new BehaviorSubject<string | null>(null);


export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const http = inject(HttpClient);
  const config = inject(ApiConfiguration);
  const token = authService.getAccessToken();

  let authReq = req;
  if (token) {
    authReq = addTokenHeader(req, token);
  }

  return next(authReq).pipe(
    catchError((error: HttpErrorResponse) => {
      if (error.status === 401 && !req.url.includes('/auth')) {
        return handle401Error(authReq, next, authService, http, config);
      }
      return throwError(() => error);
    })
  );
};

const addTokenHeader = (request: HttpRequest<any>, token: string) => {
  return request.clone({ setHeaders: { Authorization: `Bearer ${token}` } });
};

const handle401Error = (
  req: HttpRequest<any>,
  next: HttpHandlerFn,
  authService: AuthService,
  http: HttpClient,
  config: ApiConfiguration
) => {
  if (!isRefreshing) {
    isRefreshing = true;
    refreshTokenSubject.next(null);

    const refreshTkn = authService.getRefreshToken();
    if (!refreshTkn) {
      authService.logout();
      return throwError(() => new Error('No refresh token found'));
    }

    return refresh(http, config.rootUrl!, {
      requestDto: { refreshToken: refreshTkn }
    }).pipe(
      switchMap((res) => {
        isRefreshing  = false;

        const authData = res.body.data;
        if (authData && authData.accessToken) {
          authService.setSession(
            authData.accessToken,
            authData.refreshToken!,
            authData.role!
          );

          refreshTokenSubject.next(authData.accessToken);

          return next(addTokenHeader(req, authData.accessToken));
        }

        authService.logout();
        return throwError(() => new Error('Invalid refresh response'));
      }),
      catchError((err) => {
        isRefreshing = false;
        authService.logout();
        return throwError(() => err);
      })
  );
  } else {
      return refreshTokenSubject.pipe(
      filter(token => token !== null),
      take(1),
      switchMap(token => next(addTokenHeader(req, token!)))
    );
  }
};
