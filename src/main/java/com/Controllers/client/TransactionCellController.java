package com.Controllers.client;

import com.Models.Model;
import com.Models.Transaction;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionCellController  implements Initializable {

    @FXML
    private Label amount_lbl;

    @FXML
    private ImageView in_icon;

    @FXML
    private ImageView out_icon;

    @FXML
    private Label receiver_lbl;

    @FXML
    private Label sender_name;

    @FXML
    private Label tDate_lbl;

    private final Transaction transaction;

    public TransactionCellController(Transaction transaction){
        this.transaction = transaction;
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        sender_name.textProperty().bind(transaction.senderProperty());
        receiver_lbl.textProperty().bind(transaction.receiverProperty());
        amount_lbl.textProperty().bind(Bindings.concat("$ ").concat(transaction.amountProperty()));
        tDate_lbl.textProperty().bind(transaction.dateProperty().asString());

        transactionIcon();

    }

    private void transactionIcon(){
        String sender = transaction.senderProperty().get();
        String userAddress = Model.getInstance().getClient().pAddressProperty().get();

        try {

            if (sender.equals(userAddress)){
                in_icon.setImage(new Image(getClass().getResource("/Fxml/images/arrowL.png").toExternalForm()));
                out_icon.setImage(new Image(getClass().getResource("/Fxml/images/expensesRed.png").toExternalForm()));
            }else{
                in_icon.setImage(new Image(getClass().getResource("/Fxml/images/incomGreen.png").toExternalForm()));
                out_icon.setImage(new Image(getClass().getResource("/Fxml/images/arrowR.png").toExternalForm()));
            }

        } catch (Exception e) {
            System.err.println("Image is not found: "+ e.getMessage());
            e.printStackTrace();
        }
    }


}

