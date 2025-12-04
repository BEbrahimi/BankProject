package com.Controllers.Admin;

import com.Models.Client;
import com.Models.Model;
import com.views.ClientCellFactory;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;


public class DepositController implements Initializable {
    @FXML
    private TextField amount_fld;

    @FXML
    private Button deposit_btn;

    @FXML
    private TextField pAddress_fld;

    @FXML
    private ListView<Client> result_listView;

    @FXML
    private Button search_btn;

    private Client client;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        search_btn.setOnAction(event -> onClientSearch());
        deposit_btn.setOnAction(e-> onDeposit());
    }

    private void onClientSearch(){
        ObservableList<Client> searchResult = Model.getInstance().searchClient(pAddress_fld.getText());
        result_listView.setItems(searchResult);
        result_listView.setCellFactory(e->new ClientCellFactory());
        client = searchResult.get(0);
    }

    private void onDeposit(){
        double amount = Double.parseDouble(amount_fld.getText());
        double newAmount = amount + client.savingAccountProperty().get().balanceProperty().get();

        if (amount_fld.getText() != null){
            Model.getInstance().getDatabaseCon().depositSaving(client.pAddressProperty().get(),newAmount);
        }
        emptyField();
    }

    private void emptyField(){
        pAddress_fld.setText("");
        amount_fld.setText("");
    }
}

















