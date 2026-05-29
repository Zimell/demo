package com.example.demo11;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Launch extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Launch.class.getResource("order-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 889, 454);
        stage.setTitle("Заказ-наряды на ремонт Автомобилей");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
