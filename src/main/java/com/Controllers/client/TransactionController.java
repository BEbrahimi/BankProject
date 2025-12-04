package com.Controllers.client;

import com.Models.Model;
import com.Models.Transaction;
import com.views.TransactionCellFactory;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionController implements Initializable {
    @FXML
    private ListView<Transaction> list_views;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initAllTransaction();
        list_views.setItems(Model.getInstance().getAllTransaction());
        list_views.setCellFactory(e-> new TransactionCellFactory());

    }

    private void initAllTransaction(){
        if (Model.getInstance().getAllTransaction().isEmpty()){
            Model.getInstance().setAllTransaction();
        }
    }

}
