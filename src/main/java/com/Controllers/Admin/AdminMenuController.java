package com.Controllers.Admin;

import com.Models.Model;
import com.views.AdminMenuOptions;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AdminMenuController {

    @FXML
    private Button client_btn;

    @FXML
    private Button create_client_btn;

    @FXML
    private Button deposit_btn;

    @FXML
    private Button logout_Btn;


    @FXML
    private void addListener(){
        create_client_btn.setOnAction(event -> onCreateClient());
        client_btn.setOnAction(event -> onClientList());
        deposit_btn.setOnAction(event -> onDeposit());
        logout_Btn.setOnAction(event -> onLogout());

    }



    private void onCreateClient(){
        Model.getInstance().getViewFactory().getAdminSelectedMenuItem().set(AdminMenuOptions.CREATE_CLIENT);
        create_client_btn.setStyle("-fx-background-color:#76f597 ;");
        client_btn.setStyle("");
        deposit_btn.setStyle("");
    }

    private void onClientList(){
        Model.getInstance().getViewFactory().getAdminSelectedMenuItem().set(AdminMenuOptions.CLIENT);
        create_client_btn.setStyle("");
        deposit_btn.setStyle("");
        client_btn.setStyle("-fx-background-color:#76f597 ;");
    }

    private void onDeposit(){
        Model.getInstance().getViewFactory().getAdminSelectedMenuItem().set(AdminMenuOptions.DEPOSIT);
        create_client_btn.setStyle("");
        client_btn.setStyle("");
        deposit_btn.setStyle("-fx-background-color:#76f597 ;");
    }

    private void onLogout(){
        // get stage
        Stage stage = (Stage) client_btn.getScene().getWindow();

        // close the client window
        Model.getInstance().getViewFactory().closeStage(stage);

        // show login window
        Model.getInstance().getViewFactory().showLoginWindow();

        // Flag
        Model.getInstance().setAdminLoginSuccessFlag(false);

    }
}
