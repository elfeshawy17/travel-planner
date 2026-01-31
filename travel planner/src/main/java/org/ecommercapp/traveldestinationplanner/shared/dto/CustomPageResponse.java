package org.ecommercapp.traveldestinationplanner.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CustomPageResponse<T> {
    private List<T> content;
    private Long totalElements;
    private Integer totalPages;
    private Boolean isLast;

    public static <T, E> CustomPageResponse<T> of(Page<E> page, List<T> content) {
        return new CustomPageResponse<>(
                content,
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}