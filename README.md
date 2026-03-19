# Java Hibernate Übung

- MySQL Docker container
- mit Maven archetype neues Projekt initialisiert
- `Movie.java` mit Member Variablen
- Hibernate via JPA: `resources/META-INF/persistence.xml`
    - Enthält Driver, URL, User, pwd
    - Alternative via `hibernate.properties`
- `Persistence.createEntityManagerFactory` aufrufen
- Vererben/erweitern einer `javafx.application.Application` Class
    - `start(stage)` überschreiben
    - launch mit `launch()`    *<- hält den Thread auf*
    - Aufbau
        - `Stage`
        - `Scene`
        - `VBox root`
        - `TableView table`
        - `TableColumn titleCol genreCol`
        - + `ObservableList(List<Movie>)` für `table.setItems`
- Am Ende aufgeteilt in
    - model.Movie
    - ui.MainWindow
    - persistence.MovieRepository (interface)
    - persistence.SqlMovieRepository
    - MovieController
        - wrapper für ObservableList und befüllt sie mit Daten auf Repository
        - hier kann Repository einfach ausgetauscht werden
    - MovieApp
        - übergibt MovieController an MainWindow
        - MainWindow ruft dann Funktionen von Controller auf (wie `getObservableMovies, load, addMovie`)
        - -> UI muss weder das tatsächliche Repository noch das Interface kennen

# Setup

Complie:

```
mvn clean compile
```

Ausführen mit:

```
mvn javafx:run
```

Funktioniert dank JavaFX-Maven-Plugin (siehe pom.xml `<build>` Abschnitt)

# Gedanken

Interessant war eigentlich der Aufbau von 0. Mit Maven + `archetype:generate` + Apache's [Maven-Quickstart-Archetype](https://maven.apache.org/archetypes/maven-archetype-quickstart/) Projekt erstellt, docker mysql DB gestartet. Hibernate und andere Dependencies zur `pom.xml` hinzugefügt. Data-Entity (`Movie.java`) erstellt. Hibernate Docs folgen für `persistence.xml`. App-Test um Docker-Hibernate verbindung zu testen und erste Daten einzufügen. JavaFX Application erweitern/überschreiben. Und letztendlich die Architektur aufteilen (siehe Oben).
