package org.example.finance_app_project;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {
    @Override
    public void start(Stage stage) {
        FinanceTrackerView.show(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}