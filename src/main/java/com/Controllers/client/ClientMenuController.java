package com.Controllers.client;

import com.Models.Model;
import com.views.ClientMenuOptions;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class ClientMenuController {

    @FXML
    private Button accountsBtn;

    @FXML
    private Button dashboardBtn;

    @FXML
    private Button logoutBtn;

    @FXML
    private Button profileBtn;

    @FXML
    private Button reportBtn;

    @FXML
    private Button transactionBtn;


    @FXML
    private void addListener(){
        dashboardBtn.setOnAction(event -> onDashboard());
        transactionBtn.setOnAction(event -> onTransaction());
        accountsBtn.setOnAction(event -> onAccount());
        logoutBtn.setOnAction(event -> onLogout());
        profileBtn.setOnAction(event -> onProfile());

    }


    private void onDashboard(){
        Model.getInstance().getViewFactory()
                .getClientSelectedMenuItem()
                .set(ClientMenuOptions.DASHBOARD);
        dashboardBtn.setStyle("-fx-background-color:#76f597 ;");
        accountsBtn.setStyle("");
        transactionBtn.setStyle("");
    }
    private void onTransaction(){
        Model.getInstance().getViewFactory()
                .getClientSelectedMenuItem()
                .set(ClientMenuOptions.TRANSACTION);
        transactionBtn.setStyle("-fx-background-color:#76f597 ;");
        dashboardBtn.setStyle("");
        accountsBtn.setStyle("");
    }

    private void onAccount(){
        Model.getInstance().getViewFactory()
                .getClientSelectedMenuItem()
                .set(ClientMenuOptions.ACCOUNT);
        accountsBtn.setStyle("-fx-background-color:#76f597 ;");
        transactionBtn.setStyle("");
        dashboardBtn.setStyle("");
    }

    private void onProfile(){
        Model.getInstance().getViewFactory()
                .getClientSelectedMenuItem()
                .set(ClientMenuOptions.PROFILE);
        accountsBtn.setStyle("-fx-background-color:#76f597 ;");
        transactionBtn.setStyle("");
        dashboardBtn.setStyle("");
    }


    private void onLogout(){
        // get stage
        Stage stage = (Stage) dashboardBtn.getScene().getWindow();

        // close the client window
        Model.getInstance().getViewFactory().closeStage(stage);

        // show login window
        Model.getInstance().getViewFactory().showLoginWindow();

        // Flag
        Model.getInstance().setClientLoginSuccessFlag(false);

    }

}
