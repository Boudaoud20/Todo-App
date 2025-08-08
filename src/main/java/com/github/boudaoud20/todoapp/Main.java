package com.github.boudaoud20.todoapp;

import io.github.palexdev.materialfx.theming.JavaFXThemes;
import io.github.palexdev.materialfx.theming.MaterialFXStylesheets;
import io.github.palexdev.materialfx.theming.UserAgentBuilder;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.util.Objects;


public class Main extends javafx.application.Application {

    @Override
    public void start(Stage stage) throws Exception {
        //adding MaterialFX stylesheets and themes
        UserAgentBuilder.builder().
                themes(JavaFXThemes.MODENA).
                themes(MaterialFXStylesheets.forAssemble(true)).
                setResolveAssets(true)
                        .setDeploy(true).build().setGlobal();

        Parent root = new FXMLLoader(getClass().getResource("todo.fxml")).load();
        Image image= new Image(Objects.requireNonNull(getClass().getResourceAsStream("icon.png")));
        stage.getIcons().add(image);
        Scene scene = new Scene(root, 800, 650);
        scene.setFill(Color.TRANSPARENT);
        stage.initStyle(StageStyle.DECORATED);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/com/github/boudaoud20/todoapp/styles/styles.css")).toExternalForm());
        stage.setTitle("Todo App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
