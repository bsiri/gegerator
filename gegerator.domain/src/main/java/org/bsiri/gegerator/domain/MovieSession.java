package org.bsiri.gegerator.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Objects;

/**
 * The id is null until the session is inserted in the database.
 */
public record MovieSession(
    @Id Long id,
    // r2dbc isn't yet as mature as JPA unfortunately
    // so we cannot map directly the Movie entity
    // It's no so bad though, because I don't need to
    // manager complex grapes of entities.
    Long movieId,
    Theater theater,
    @Column("DAY_NAME") DayOfWeek day,
    LocalTime startTime,
    EventRating rating
) implements RatableEvent, PlannableEvent {

    public MovieSession {
        Objects.requireNonNull(movieId, "movieId");
        Objects.requireNonNull(theater, "theater");
        Objects.requireNonNull(day, "day");
        Objects.requireNonNull(startTime, "startTime");
        Objects.requireNonNull(rating, "rating");
        // only days from thursday to sunday are allowed
        if (day.getValue() < DayOfWeek.WEDNESDAY.getValue()){
            throw new IllegalArgumentException("Days allowed are from WEDNESDAY to SUNDAY inclusive, but got : "+day.name());
        }
    }

    public static MovieSession of(long id, long movieId, Theater theater, DayOfWeek day, LocalTime startTime, EventRating rating){
        return new MovieSession(id, movieId, theater, day, startTime, rating);
    }
}