# Gegerator

A tool for planning as many events as possible at the Gerardmer movies festival.

- [MANUAL.md](MANUAL.md): what it does and how to use it
- [PLANNER.md](PLANNER.md): how the Wizard finds the best roadmap
- [ReleaseNotes.md](ReleaseNotes.md): what's new
- [RELEASE.md](RELEASE.md): how to publish a new version

# Quick start

The latest version is 1.2.0.RELEASE. The app will be served at `http://localhost:8080`.

### With Docker

```bash
docker run --rm --name gegerator -p 8080:8080 bsiri/gegerator:1.2.0.RELEASE
```

### From the sources

You need Java 25 (Maven is downloaded by the wrapper `./mvnw`, Node and npm by the build):

```bash
git checkout v1.2.0.RELEASE
./mvnw clean install
java -jar gegerator.server/target/gegerator.server-1.2.0.RELEASE.jar
```

### Good to know

* **Your data only live in memory**: they are gone when the app stops. Save them to a file with the button with the 
  Up/Down arrows ("Sauver"), and load them back with the same button ("Charger").
* When refreshing the page, if the Wizard was enabled, you will need to re-enable it.
* You need a reasonably recent browser (ES2022).

# Development

### Tooling

* Java 25, both to build and to run
* Maven 3.8 or later, or the wrapper `./mvnw`
* Node v24.24.0 and npm 11.21.3, only if you want to run the npm commands yourself. Avoid npm 10: it would silently 
  ignore the cooldown set in `gegerator-client/.npmrc`.

### Modules

* `gegerator`: the umbrella project that manages the other modules.
* `gegerator.domain`: the domain objects, and the planners used by the Wizard.
* `gegerator.server`: the backend (web + services), and the main module. It depends on `gegerator.domain` and 
  `gegerator-client`, and produces an executable jar that embeds everything.
* `gegerator-client`: the Angular front end, packaged as a jar as well. See its [MAINTAIN.md](gegerator-client/MAINTAIN.md).
* `gegerator-jmh`: benchmarks of the planners. It is not part of the application, nor of the main build. 
  See its [Notes.md](gegerator-jmh/Notes.md).

### Useful commands

With Maven, from the root or from a module:

* `mvn clean install`: deletes the old build, compiles, runs the backend tests, and produces the jars.
* `mvn test`: runs the backend tests only (`gegerator.domain` and `gegerator.server`).

With npm, from `gegerator-client`:

* `npm run test:once`: runs the front end tests. **The Maven build does not run them.**
* `npm run lint`: checks the code style.
* `npm run build`: builds the front end, if you want to bypass Maven.
* `npm run clean:dist`: deletes the output of the build (the directory `dist`).

### Start the backend

Run the class `org.bsiri.gegerator.Gegerator` of `gegerator.server` from your IDE, or the jar as in the quick start.

With the option `--spring.profiles.active=dev`, the H2 console is also exposed at `http://localhost:8082` (url: 
`jdbc:h2:mem:gegerator`, user: `sa`, no password). Obviously do not use that in production !

### Start the front end

With the backend running, from `gegerator-client`: `npm run startproxy`. This starts the Angular development server
at `http://localhost:4200`, which reloads the app when you change the code and forwards the API calls to the backend.

The backend also serves the front end at `http://localhost:8080`, but that is the version embedded when the jar was built: 
your changes will not show there until the next Maven build.

### Datasets

The directory `samples` contains the grids of some past festivals (movies, sessions, ratings etc), so you don't have to start 
from scratch. Load them with the button with the Up/Down arrows ("Charger").

The Wednesday was added to the festival in 2026, so only `gege_2026.json` has sessions on that day.

# Create a distribution

This builds the app for yourself. To publish a new version, see [RELEASE.md](RELEASE.md).

### Executable jar

Run `./mvnw clean install` from the root, then pick the jar `gegerator.server/target/gegerator.server-<version>.jar`.

### Docker image

Build the executable jar first, then:

```bash
cd gegerator.server
docker build . --build-arg="BUILD_VERSION=<version>" -t bsiri/gegerator:<version>
```

The version is the property `revision` of the parent pom, and is also in the name of the jars.
