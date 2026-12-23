package org.bsiri.gegerator.config;

import org.bsiri.gegerator.domain.Movie;
import org.bsiri.gegerator.domain.MovieSession;
import org.bsiri.gegerator.domain.OtherActivity;

import java.util.Collection;
import java.util.Objects;

/**
 * AppState is not a Business domain class, it's rather used as big
 * container used in data load and dump.
 */
public record AppState(
    WizardConfiguration wizardConfiguration,
    Collection<Movie> movies,
    Collection<MovieSession> sessions,
    Collection<OtherActivity> activities
) {
    public AppState {
        Objects.requireNonNull(wizardConfiguration, "wizardConfiguration");
        Objects.requireNonNull(movies, "movies");
        Objects.requireNonNull(sessions, "sessions");
        Objects.requireNonNull(activities, "activities");
    }
}
