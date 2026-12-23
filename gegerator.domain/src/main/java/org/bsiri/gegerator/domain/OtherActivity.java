package org.bsiri.gegerator.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Objects;

/**
 * The id is null until the activity is inserted in the database.
 */
public record OtherActivity(
    @Id Long id,
    @Column("DAY_NAME") DayOfWeek day,
    LocalTime startTime,
    LocalTime endTime,
    String description,
    EventRating rating
) implements RatableEvent, PlannableEvent {

    // TODO : maybe validation to enforce that
    // startTime < endTime, even though the DB does it already

    public OtherActivity {
        Objects.requireNonNull(day, "day");
        Objects.requireNonNull(startTime, "startTime");
        Objects.requireNonNull(endTime, "endTime");
        Objects.requireNonNull(description, "description");
        Objects.requireNonNull(rating, "rating");
        // only days from thursday to sunday are allowed
        if (day.getValue() < DayOfWeek.WEDNESDAY.getValue()){
            throw new IllegalArgumentException("Days allowed are from WEDNESDAY to SUNDAY inclusive, but got : "+day.name());
        }
    }

    public static OtherActivity of (long id, DayOfWeek day, LocalTime startTime, LocalTime endTime, String description, EventRating rating){
        return new OtherActivity(id, day, startTime, endTime, description, rating);
    }
}
