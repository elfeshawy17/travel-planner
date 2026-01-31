package org.ecommercapp.traveldestinationplanner.destination.repo;

import org.ecommercapp.traveldestinationplanner.destination.entity.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DestinationRepo extends JpaRepository<Destination, Long> {

    @Query("SELECT d FROM Destination d WHERE " +
            "LOWER(d.country) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(d.capital) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(d.region) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Destination> searchDestination(@Param("query") String query, Pageable pageable);

    @Query("SELECT d FROM User u JOIN u.destinations d WHERE u.id = :userId")
    List<Destination> findByUserId(@Param("userId") Long userId);
}