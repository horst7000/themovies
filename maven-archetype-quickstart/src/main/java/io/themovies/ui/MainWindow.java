package io.themovies.ui;

import io.themovies.MovieController;
import io.themovies.model.Movie;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainWindow extends Application {

    private static MovieController movieController;

    public static void setMovieController(MovieController movieController) {
        MainWindow.movieController = movieController;
    }

    @Override
    public void start(Stage stage) {
        TableView<Movie> table = new TableView<>();

        // Spalten definieren
        TableColumn<Movie, String> titleCol = new TableColumn<>("Titel");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Movie, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));

        table.getColumns().add(titleCol);
        table.getColumns().add(genreCol);

        table.setItems(movieController.getObservableMovies());

        HBox inputForm = createInputForm();
        VBox root = new VBox(table, inputForm);
        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Meine Film-Datenbank");
        stage.show();
    }

    private HBox createInputForm() {
        // 3. Eingabemaske
        TextField titleInput = new TextField();
        titleInput.setPromptText("Titel");
        TextField genreInput = new TextField();
        genreInput.setPromptText("Genre");
        Button addButton = new Button("Hinzufügen");

        addButton.setOnAction(e -> {
            movieController.addMovie(titleInput.getText(), genreInput.getText());
            titleInput.clear();
            genreInput.clear();
            movieController.load();
        });

        HBox inputForm = new HBox(10, titleInput, genreInput, addButton);
        inputForm.setPadding(new Insets(10));
        return inputForm;
    }
}
