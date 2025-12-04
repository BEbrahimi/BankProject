package com.Controllers.client;

import com.Models.Model;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {

    public BorderPane client_parent;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance().getViewFactory()
                .getClientSelectedMenuItem()
                .addListener((Observable, oldVal,newVal)->{
                    switch (newVal){
                        case TRANSACTION-> client_parent.setCenter(
                                Model.getInstance().getViewFactory().getTransaction()
                        );
                        case ACCOUNT-> client_parent.setCenter(
                                Model.getInstance().getViewFactory().getAccounts()
                        );
                        case PROFILE-> client_parent.setCenter(
                                Model.getInstance().getViewFactory().getProfile()
                        );
                        default -> client_parent.setCenter(
                                Model.getInstance().getViewFactory().getDashboardView()
                        );
                    }
        });
    }
}
