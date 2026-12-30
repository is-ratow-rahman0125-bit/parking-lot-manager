# AGENTS.md

## Project snapshot
- Single-module Maven JavaFX app (`pom.xml`); Java 21 (`maven.compiler.release=21`).
- Source root: `src/main/java`; app entrypoint: `com.parking.App` (`src/main/java/com/parking/App.java`).
- JavaFX is provided via Maven deps/plugin (`org.openjfx:javafx-controls:21.0.5`, `javafx-maven-plugin` with `mainClass=com.parking.App`).

## Commands (verified from `pom.xml`)
- Run app: `mvn clean javafx:run`
- Build/package: `mvn clean package`

## Repo conventions / gotchas
- No README, CI, test suite, formatter, lint, or typecheck config is present. Do not invent test/lint commands; if added, document them here.
- No Maven wrapper (`mvnw`) in repo; use system `mvn`.
- `.gitignore` only ignores `target/`, `.idea/`, `*.iml`.
- Keep changes minimal and aligned with existing plain-JavaFX structure unless the task requires a larger refactor.

## Project: Parking Lot Manager (Java, Maven, JavaFX)
- Packages: com.parking.model, policy, service, ui
- Do not modify pom.xml unless asked
- Write files as UTF-8 without BOM
- Core: multi-floor lot, compact/regular/large spots, auto spot assignment on entry, ticket issue, exit with fee calculation, fee rules by vehicle type and duration, reserved and handicapped spots, lot-full notice, daily revenue report
- Design: abstract Vehicle (Motorcycle, Car, Truck), generic Lot<S extends Spot>, Floor, Ticket, FeePolicy interface with hourly and flat-rate implementations
- Streams/lambdas: occupancy by floor (groupingBy + counting), first free spot (filter + findFirst), fee rules as lambdas, revenue with reduce
- JavaFX: GridPane per floor with spots coloured by status (free, occupied, reserved), entry and exit panels, live occupancy bar
=