package com.Controllers.Admin;

import com.Models.Model;
import javafx.fxml.Initializable;

import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {
    public BorderPane admin_parent;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance().getViewFactory().getAdminSelectedMenuItem().addListener((Observable, oldVal,newVal)->{
                    switch (newVal){
                        case CREATE_CLIENT-> admin_parent.setCenter(
                                Model.getInstance().getViewFactory().getCreateClient()
                        );
                        case CLIENT-> admin_parent.setCenter(
                                Model.getInstance().getViewFactory().getClientList()
                        );

                        case DEPOSIT-> admin_parent.setCenter(
                                Model.getInstance().getViewFactory().getDepositView()
                        );

                    }
                });
    }
}
