package com.Controllers.Admin;
import com.Models.Client;
import com.Models.Model;
import com.views.ClientCellFactory;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;


public class ClientListController implements Initializable {
    @FXML
    private ListView<Client> client_listView;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       initData();
       client_listView.setItems(Model.getInstance().getClients());
       client_listView.setCellFactory(e->new ClientCellFactory());
    }

    private void initData(){
        Model.getInstance().setClients();
    }
}
