# How to release

The process is manual on purpose: once a year is not worth automating. Run the commands from the root of the project, in
the same terminal, so that the variables stay defined:

```bash
VERSION=1.2.0.RELEASE     # <major>.<minor>.<micro>.RELEASE
BRANCH=1.1.2-SNAPSHOT     # the development branch
NEXT=1.2.1-SNAPSHOT       # the next version, see C
```

Nothing is public until step B: if anything goes wrong in A, see "Giving up" below.

## A - Prepare

1. Start clean: be on the development branch, with everything committed and **pushed**.
   ```bash
   git switch $BRANCH && git status
   ```
2. Set the version in these files:
   - `pom.xml`: the property `revision`
   - `gegerator-jmh/pom.xml`: the property `gegerator.domain.version`
   - `README.md`: the commands of the quick start
   - `ReleaseNotes.md`: the section of this version

   Check that none was forgotten, then commit:
   ```bash
   grep -n "$VERSION" pom.xml gegerator-jmh/pom.xml README.md
   git commit -am "Releasing $VERSION"
   ```
3. Build, which also runs the backend tests. Then run the front end tests, because Maven does not:
   ```bash
   ./mvnw clean install
   (cd gegerator-client && npm run test:once)
   ```
4. Build the docker image and start it:
   ```bash
   docker build gegerator.server --build-arg="BUILD_VERSION=$VERSION" -t gegerator:candidate
   docker run --rm --name gegerator -p 8080:8080 gegerator:candidate
   ```
5. Test it at `http://localhost:8080`: load a sample, create and edit a movie, a session and an activity, turn the Wizard on,
   export the roadmap, save the grid and load it back. Then stop it with Ctrl-C.

### Giving up

Nothing was published, so just drop the release commit and the image. The first command deletes every commit and change
that was not pushed, hence the step A.1:
```bash
git reset --hard origin/$BRANCH
docker rmi gegerator:candidate
```

## B - Release

1. The sources. Mind the `v` in the name of the tag:
   ```bash
   git switch master && git pull
   git merge --ff-only $BRANCH
   git tag -a v$VERSION -m "Release $VERSION"
   git push origin master v$VERSION
   ```
2. The docker image: publish the very image that was tested, do not build it again.
   ```bash
   docker login
   docker tag gegerator:candidate bsiri/gegerator:$VERSION
   docker tag gegerator:candidate bsiri/gegerator:latest
   docker push bsiri/gegerator:$VERSION
   docker push bsiri/gegerator:latest
   ```

Once published, a version never changes. If a bug shows up, fix it and release the next micro version.

## C - Prepare the next round

Create the next development branch from master. Its version is the released one + 0.0.1; it can still become a minor or major
version when released.

```bash
git switch -c $NEXT master
```

Set `$NEXT` in `pom.xml` and `gegerator-jmh/pom.xml` (not in the README, which gives the latest release), then:

```bash
git commit -am "preparing version $NEXT"
git push -u origin $NEXT
```

The former development branch can now be deleted (in that order, otherwise git refuses the second command):
```bash
git push origin --delete $BRANCH
git branch -d $BRANCH
```
