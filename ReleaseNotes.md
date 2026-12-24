# Version 1.2.0

- The Wizard now finds the best possible roadmap, even on a full festival grid, and in no time. It used to settle
    for an approximation on large grids. Curious about how it works ? See [PLANNER.md](PLANNER.md).
- Turbo session: create a session by typing it in one go, eg "casino vendredi 935 alien".
- New export, "Exporter le plan de réservation": lists your sessions in the order you should book them, the most disputed first.
- When a movie is already planned in another session, a link now leads to that session.
- The grid is closer to the official one (MCL now comes before Paradiso), and the creation buttons moved to the header of each day.
- Added the grid of the 2026 edition to the samples.
- Technical: now requires Java 25. Upgraded to Spring Boot 4.2 and Angular 22, security fixes included.

# Version 1.1.1

- Added timeline marker in the main view, to give better visual cue on the passing of time.
- Cosmetics and bugfixes
- Security fixes mostly by upgrading to Angular 21.
- When running with `--spring.profiles.active=dev`, exposes the H2 console at `http://localhost:8082`. Note meant for
    production of course.

# Version 1.1.0

- Added Wednesday as a full day (since Gerardmer edition 2026)
- Updated the travel time constraints between theaters
- Create Dialogs: the "OK" button has been renamed to "Next", and will automatically reopen (unless closed with "Cancel")
- Create/Update Dialogs: pressing Enter will now submit the form if it is valid
- Bugfixes in the GUI