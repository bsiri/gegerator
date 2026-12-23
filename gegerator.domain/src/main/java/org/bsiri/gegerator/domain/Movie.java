package org.bsiri.gegerator.domain;

import org.springframework.data.annotation.Id;

import java.time.Duration;
import java.util.Objects;

/**
 * The id is null until the movie is inserted in the database.
 */
public record Movie(@Id Long id, String title, Duration duration, MovieRating rating) implements Identifiable {

    public Movie {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(duration, "duration");
        Objects.requireNonNull(rating, "rating");
    }

    @Override
    public String toString(){
        long seconds = duration.getSeconds();
        String strDuration = String.format("%02d:%02d", seconds / 3600, (seconds % 3600) / 60);
        return String.format(
            "Movie(id=%d, title='%s', duration=%s, rating=%s)", this.id, this.title, strDuration, rating
        );
    }

    public static Movie of(Long id, String title, Duration duration, MovieRating rating){
        return new Movie(id, title, duration, rating);
    }

}
