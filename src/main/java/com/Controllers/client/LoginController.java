package com.Controllers.client;

import com.Models.Model;
import com.views.AccountType;
import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    @FXML
    private Button acc_btn;

    @FXML
    private Label UserNameLbl;
    @FXML
    private ChoiceBox<AccountType> acc_selector;


    @FXML
    private Label error_lbl;

    @FXML
    private PasswordField password;

    @FXML
    private TextField userName;


    public void LoginBtn(){
       acc_btn.setOnAction(event -> onLogin());

    }

    private void handleFailedLogin(){
        userName.setText("");
        password.setText("");
        error_lbl.setText("Invalid user name or password");
        error_lbl.setVisible(true);
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> error_lbl.setVisible(false));
        pause.play();
    }


    private void onLogin(){
        Stage stage = (Stage) error_lbl.getScene().getWindow();
        if (Model.getInstance().getViewFactory().getLoginAccountType() == AccountType.CLIENT){
            Model.getInstance().evaluateClient(userName.getText(),password.getText());
            if (Model.getInstance().getClientLoginSuccessFlag()){
                Model.getInstance().getViewFactory().showClientWindow();
                Model.getInstance().getViewFactory().closeStage(stage);
            }else {

                handleFailedLogin();

            }
        }else{
            Model.getInstance().evaluateAdmin(userName.getText(),password.getText());
            if (Model.getInstance().getAdminLoginSuccessFlag()){
                Model.getInstance().getViewFactory().showAdminWindow();
                Model.getInstance().getViewFactory().closeStage(stage);
            }else{
                handleFailedLogin();
            }
        }
    }


    private void setAcc_selector(){
        Model.getInstance().getViewFactory().setLoginAccountType(acc_selector.getValue());

        if (acc_selector.getValue() == AccountType.CLIENT){
            UserNameLbl.setText("Payee Address:");
        }else{
            UserNameLbl.setText("User Name:");
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        acc_selector.setItems(FXCollections.observableArrayList(AccountType.CLIENT,AccountType.ADMIN));
        acc_selector.setValue(Model.getInstance().getViewFactory().getLoginAccountType());
        acc_selector.valueProperty().addListener(observable -> setAcc_selector());

    }
}
