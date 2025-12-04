package com.Controllers.client;

import com.Models.Model;
import com.Models.Transaction;
import com.views.TransactionCellFactory;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class Dashboard implements Initializable {
    @FXML
    private TextField amount_fld;

    @FXML
    private Label checking_account_num;

    @FXML
    private Label checking_bal;

    @FXML
    private Label expense_lbl;

    @FXML
    private Label incom_lbl;

    @FXML
    private Label login_date;

    @FXML
    private TextArea message_fld;

    @FXML
    private TextField payee_fld;

    @FXML
    private Label saving_account_num;

    @FXML
    private Label saving_bal;

    @FXML
    private Button send_money_btn;

    @FXML
    private ListView<Transaction> transaction_listView;

    @FXML
    private Label user_name;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        bindDAta();
        initLT();
        transaction_listView.setItems(Model.getInstance().getLatestTransaction());
        transaction_listView.setCellFactory(e->new TransactionCellFactory());

        send_money_btn.setOnAction(event -> onSendMoney());


        accountSummary();


    }

    private void bindDAta(){
        user_name.textProperty().bind(Bindings.concat("Hi, ").concat(Model.getInstance().getClient().firstNameProperty()));
        login_date.setText("Today: "+LocalDate.now());
        checking_bal.textProperty().bind(Bindings.concat("$ ").concat(Model.getInstance().getClient().checkingAccountProperty().get().balanceProperty()));
        checking_account_num.textProperty().bind(Model.getInstance().getClient().checkingAccountProperty().get().accountNumberProperty());
        saving_bal.textProperty().bind(Bindings.concat("$ ").concat(Model.getInstance().getClient().savingAccountProperty().get().balanceProperty()));
        saving_account_num.textProperty().bind(Model.getInstance().getClient().savingAccountProperty().get().accountNumberProperty());

    }

    private void initLT(){
        if (Model.getInstance().getLatestTransaction().isEmpty()){
            Model.getInstance().setLatestTransaction();
        }
    }


//    Send Money
    private void onSendMoney(){
        String receiver = payee_fld.getText();
        double amount = Double.parseDouble(amount_fld.getText());
        String message = message_fld.getText();
        String sender = Model.getInstance().getClient().pAddressProperty().get();
        ResultSet resultSet = Model.getInstance().getDatabaseCon().searchClient(receiver);

        try{
            if (resultSet.isBeforeFirst()){
                Model.getInstance().getDatabaseCon().updateBalance(receiver,amount,"ADD");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Model.getInstance().getDatabaseCon().updateBalance(sender,amount,"SUB");

        Model.getInstance().getClient().savingAccountProperty().get().setBalance(Model.getInstance().getDatabaseCon().getSavingsAccountBalance(sender));

        Model.getInstance().getDatabaseCon().newTransaction(sender,receiver,amount,message);

        payee_fld.setText("");
        amount_fld.setText("");
        message_fld.setText("");
    }



    private void accountSummary(){
        double income = 0;
        double expenses = 0;
        if (Model.getInstance().getAllTransaction().isEmpty()){
            Model.getInstance().setAllTransaction();
        }
        for (Transaction transaction: Model.getInstance().getAllTransaction()){
            if (transaction.senderProperty().get().equals(Model.getInstance().getClient().pAddressProperty().get())){
                expenses = expenses +transaction.amountProperty().get();
            }else{
                income = income + transaction.amountProperty().get();
            }
        }
        incom_lbl.setText("+ $ "+income);
        expense_lbl.setText("- $ "+expenses);
    }





}















