package com.Models;
import com.views.AccountType;
import com.views.CheckingAccount;
import com.views.SavingAccount;
import com.views.ViewFactory;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Model {
    private static Model model;
    private final ViewFactory viewFactory;
    private final DatabaseCon databaseCon;

//    Client data section
    private final Client client;
    private boolean clientLoginSuccessFlag;
    private final ObservableList<Transaction> latestTransaction;
    private final ObservableList<Transaction> allTransaction;


//    Admin Data Section
    private boolean adminLoginSuccessFlag;
    private final ObservableList<Client> clients;


    private Model(){
        this.viewFactory = new ViewFactory();
        this.databaseCon = new DatabaseCon();
    //   client section
        this.clientLoginSuccessFlag = false;
        this.client = new Client("","","",null,null,null,null);

        this.latestTransaction = FXCollections.observableArrayList();
        this.allTransaction = FXCollections.observableArrayList();

//        Admin Section
        this.adminLoginSuccessFlag = false;

        this.clients = FXCollections.observableArrayList();

    }


    public DatabaseCon getDatabaseCon(){return databaseCon;}


    public static synchronized Model getInstance(){
        if (model == null){
            model = new Model();
        }
        return model;
    }
    public ViewFactory getViewFactory(){
        return viewFactory;
    }

    /*
    Client Method section
    */
    String msg = "Please check your name  or password and try again.";
    public void showAlert(){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText("Login Failed!");
        alert.setContentText(msg);
    }
    public boolean getClientLoginSuccessFlag(){return this.clientLoginSuccessFlag;}
    public void setClientLoginSuccessFlag(boolean flag){this.clientLoginSuccessFlag = flag; }

    public Client getClient(){
        return client;
    }

    public void evaluateClient(String pAddress, String password){
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;

        ResultSet resultSet = databaseCon.getClientData(pAddress,password);

        try {
            if (resultSet != null && resultSet.next()){
                this.client.firstNameProperty().set(resultSet.getString("FirstName"));
                this.client.lastNameProperty().set(resultSet.getString("LastName"));
                this.client.pAddressProperty().set(resultSet.getString("PayeeAddress"));
//                12-08-2025
                String[] dateParts = resultSet.getString("Date").split("-");
                LocalDate date  = LocalDate.of(
                        Integer.parseInt(dateParts[0]),
                        Integer.parseInt(dateParts[1]),
                        Integer.parseInt(dateParts[2])
                );

                checkingAccount = getCheckingAccount(pAddress);
                savingAccount = getSavingAccount(pAddress);
                this.client.checkingAccountProperty().set(checkingAccount);
                this.client.savingAccountProperty().set(savingAccount);
                this.client.dateProperty().set(date);
                this.clientLoginSuccessFlag =true;

            }else {
                this.clientLoginSuccessFlag = false;
                showAlert();

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
// Transaction
    private void prepareTransaction(ObservableList<Transaction> transactions, int limit){
        ResultSet resultSet = databaseCon.getTransactions(this.client.pAddressProperty().get(),limit);
        try{
            while (resultSet.next()){
                String sender = resultSet.getString("Sender");
                String receiver = resultSet.getString("Receiver");
                double amount = resultSet.getDouble("Amount");
                String dateString = resultSet.getString("Date");
                LocalDate date;
                if (dateString != null && dateString.contains("-")){
                    try {
                        String[] dateParts = dateString.split("-");
                        date = LocalDate.of(
                                Integer.parseInt(dateParts[0]),
                                Integer.parseInt(dateParts[1]),
                                Integer.parseInt(dateParts[2])
                        );
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }else{
                    date = LocalDate.now();
                }
                String message = resultSet.getString("Message");
                transactions.add(new Transaction(sender,receiver,amount,date,message));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setLatestTransaction(){
        prepareTransaction(this.latestTransaction, 4);
    }
    public ObservableList<Transaction> getLatestTransaction(){
        return latestTransaction;
    }



    public void setAllTransaction(){
        prepareTransaction(this.allTransaction,-1);
    }

    public ObservableList<Transaction> getAllTransaction() {
        return allTransaction;
    }
    //    Admin Method section

    public boolean getAdminLoginSuccessFlag(){
        return this.adminLoginSuccessFlag;
    }

    public void setAdminLoginSuccessFlag(boolean adminLoginSuccessFlag) {
        this.adminLoginSuccessFlag = adminLoginSuccessFlag;
    }



    public void evaluateAdmin(String userName, String password){
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;

        ResultSet resultSet = databaseCon.getAdminData(userName,password);

        try {
            if (resultSet.isBeforeFirst()){
                this.adminLoginSuccessFlag = true;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public ObservableList<Client> getClients(){
        return clients;
    }

    public void setClients(){
        clients.clear();
        CheckingAccount checkingAccount;
        SavingAccount savingAccount;
        ResultSet resultSet = getDatabaseCon().getAllClientData();
        try{
            while (resultSet.next()){
                String fname = resultSet.getString("FirstName");
                String lname = resultSet.getString("LastName");
                String pAddress = resultSet.getString("PayeeAddress");
                String imgName = resultSet.getString("ImageName");
                String[] dateParts = resultSet.getString("Date").split("-");
                LocalDate date = LocalDate.of(Integer.parseInt(dateParts[0]),Integer.parseInt(dateParts[1]),Integer.parseInt(dateParts[2]));
                checkingAccount = getCheckingAccount(pAddress);
                savingAccount = getSavingAccount(pAddress);

                clients.add(new Client(fname,lname,pAddress,checkingAccount,savingAccount,date,imgName));


            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public CheckingAccount getCheckingAccount(String pAddress){
        CheckingAccount account = null;
        ResultSet resultSet = getDatabaseCon().getCheckingAccountData(pAddress);

        try{
            if (resultSet != null && resultSet.next()){
                String num = resultSet.getString("AccountNumber");
                int tLimit = (int) resultSet.getDouble("TransactionLimit");
                double balance = resultSet.getDouble("Balance");

                account = new CheckingAccount(pAddress,num,balance,tLimit);

            }
            else{
                System.out.println("No checking account found for address: " + pAddress);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return  account;
    }

    public SavingAccount getSavingAccount(String pAddress){
        SavingAccount account = null;
        ResultSet resultSet = getDatabaseCon().getSavingAccountData(pAddress);

        try{
            if (resultSet != null && resultSet.next()){
                String num = resultSet.getString("AccountNumber");
                int wLimit = (int) resultSet.getDouble("WithdrawalLimit");
                double balance = resultSet.getDouble("Balance");

                account = new SavingAccount(pAddress,num,balance,wLimit);

            }
            else{
                System.out.println("No checking account found for address: " + pAddress);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return  account;
    }

// deposit section

    public ObservableList<Client> searchClient(String pAddress){
        ObservableList<Client> searchResult = FXCollections.observableArrayList();
        ResultSet resultSet = databaseCon.searchClient(pAddress);
        try{
            if (resultSet.next()){
                CheckingAccount checkingAccount = getCheckingAccount(pAddress);
                SavingAccount savingAccount = getSavingAccount(pAddress);

                String fname = resultSet.getString("FirstName");
                String lname = resultSet.getString("LastName");
                String imaName =resultSet.getString("ImageName");

                String[] dateParts = resultSet.getString("Date").split("-");
                LocalDate date = LocalDate.of(Integer.parseInt(dateParts[0]),
                        Integer.parseInt(dateParts[1]),
                        Integer.parseInt(dateParts[2])
                );

                searchResult.add(new Client(fname,lname,pAddress,checkingAccount,savingAccount,date,imaName));

            }else{
                System.out.println("Error");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
return searchResult;
    }


}














