package com.MyProject.bookkaro.catalog.repository;


import com.MyProject.bookkaro.catalog.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    //THE overlap check (session 8). Two time ranges [aStart,aEnd) and
    //[bStart,bEnd) overlap exactly when: aStart < bEnd AND aEnd > bStart.
    //Memorize that line - it is a top interview question on its own.
    boolean existsByScreenIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long screenId, LocalDateTime newEndTime, LocalDateTime newStartTime);

    //browse with OPTIONAL filters: a null parameter switches its condition off.
    //join fetch loads screen+venue+movie in ONE query - without it, mapping
    //each show to a DTO would fire extra queries per row (the N+1 problem).
    //cast(:param as Type) is REQUIRED: Postgres can't infer the type of a
    //bind param used only in "IS NULL" and fails with
    //"could not determine data type of parameter $N".
    @Query("""
            select s from Show s
            join fetch s.screen sc
            join fetch sc.venue v
            join fetch s.movie m
            where (cast(:city as String) is null or lower(v.city) = lower(cast(:city as String)))            and (cast(:movieId as Long) is null or m.id = :movieId)
            and (cast(:fromTime as LocalDateTime) is null or s.startTime >= :fromTime)
            and (cast(:toTime as LocalDateTime) is null or s.startTime < :toTime)
            order by s.startTime
            """)
    List<Show> search(@Param("city") String city,
                      @Param("movieId") Long movieId,
                      @Param("fromTime") LocalDateTime fromTime,
                      @Param("toTime") LocalDateTime toTime);

    //single show with everything the seat-map header needs, in one query
    @Query("""
            select s from Show s
            join fetch s.screen sc
            join fetch sc.venue
            join fetch s.movie
            where s.id = :id
            """)
    java.util.Optional<Show> findByIdWithDetails(@Param("id") Long id);
}