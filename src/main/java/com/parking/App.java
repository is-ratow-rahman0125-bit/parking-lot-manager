package com.parking;

import com.parking.ui.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Parking Lot Manager");
        stage.setScene(new Scene(new MainView(), 650, 500));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}