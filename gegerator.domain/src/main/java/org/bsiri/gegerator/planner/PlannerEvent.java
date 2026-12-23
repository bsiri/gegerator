package org.bsiri.gegerator.planner;


import org.bsiri.gegerator.domain.*;

import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * Note: a plain class rather than a record, so that equality remains the identity
 * (RankedPathGraphPlanner uses the events as map keys) and the getters keep their names.
 */
public class PlannerEvent implements TimeAndSpaceLocation {
    private final PlannableEvent representedEvent;
    private final String name;
    private final long score;

    /**
     * Movie Id (may be null if it represents an OtherActivity)
     */
    private final Long movie;

    /**
     * Theater (may be null if represents an OtherActivity)
     */
    private final Theater theater;

    private final DayOfWeek day;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public PlannerEvent(PlannableEvent representedEvent, String name, long score, Long movie,
                        Theater theater, DayOfWeek day, LocalTime startTime, LocalTime endTime) {
        this.representedEvent = representedEvent;
        this.name = name;
        this.score = score;
        this.movie = movie;
        this.theater = theater;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public PlannableEvent getRepresentedEvent(){ return representedEvent; }
    public String getName(){ return name; }
    public long getScore(){ return score; }
    public Long getMovie(){ return movie; }
    public Theater getTheater(){ return theater; }
    public DayOfWeek getDay(){ return day; }
    public LocalTime getStartTime(){ return startTime; }
    public LocalTime getEndTime(){ return endTime; }

    @Override
    public String toString(){
        return name;
    }

    public static PlannerEvent of(MovieSession session, Movie movie, int score){
        return new PlannerEvent(
                session,
                String.format("%s - %s - %s - %s",
                        session.day(),
                        session.startTime(),
                        session.theater(),
                        movie.title()
                ),
                score,
                movie.id(),
                session.theater(),
                session.day(),
                session.startTime(),
                session.startTime().plus(movie.duration())
        );
    }

    public static PlannerEvent of(OtherActivity activity, int score){
        return new PlannerEvent(
                activity,
                String.format("%s - %s - %s",
                        activity.day(),
                        activity.startTime(),
                        activity.description()
                ),
                score,
                /*
                 FIXME: here we assign a Long because we have to (the Planner
                  expects one), but it does not represent a Movie.
                    Here we use a surrogate ID instead.
                    Using minus (activity.getId() works fine for our purpose:
                    - no conflict with movie ids (no movie id is negative),
                    - no conflict with other activities (per definition of an OtherActivity id)
                  Still this is semantically sloppy.
                */
                - activity.id(),
                null,
                activity.day(),
                activity.startTime(),
                activity.endTime()
        );
    }


}
