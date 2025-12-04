package com;
import com.Models.Model;
import javafx.application.Application;
import javafx.stage.Stage;
import java.io.IOException;

public class MainClass extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Model.getInstance().getViewFactory().showLoginWindow();
    }

}
