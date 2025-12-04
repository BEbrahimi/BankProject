package com.Controllers.Admin;
import com.Models.Client;
import com.Models.Model;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientCellController implements Initializable {

    @FXML
    private Label ch_acc_lbl;

    @FXML
    private Label date_lbl;

    @FXML
    private Button delete_btn;

    @FXML
    private Label fName_lbl;

    @FXML
    private Label lName_lbl;

    @FXML
    private Label pAddress;

    @FXML
    private Label sv_acc_lbl;

    private final Client client;

    public ClientCellController(Client client){
        this.client = client;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fName_lbl.textProperty().bind(client.firstNameProperty());
        lName_lbl.textProperty().bind(client.lastNameProperty());
        pAddress.textProperty().bind(client.pAddressProperty());
        ch_acc_lbl.textProperty().bind(client.checkingAccountProperty().asString());
        sv_acc_lbl.textProperty().bind(client.savingAccountProperty().asString());
        date_lbl.textProperty().bind(client.dateProperty().asString());
    }

}