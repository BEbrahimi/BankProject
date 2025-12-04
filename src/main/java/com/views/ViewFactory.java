package com.views;

import com.Controllers.Admin.AdminController;
import com.Controllers.client.ClientController;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class ViewFactory {

    private AccountType loginAccountType;
//    Client
    private final ObjectProperty<ClientMenuOptions> clientSelectedMenuItem;
    private AnchorPane dashboardView;
    private AnchorPane transaction;
    private AnchorPane accounts;
    private AnchorPane profile;
    //    Admin
    private AnchorPane createClient;
    private final ObjectProperty<AdminMenuOptions> adminSelectedMenuItem;
    private AnchorPane clientList;
    private AnchorPane depositView;


    public ViewFactory(){
        this.loginAccountType = AccountType.CLIENT;
        this.clientSelectedMenuItem = new SimpleObjectProperty<>();
        this.adminSelectedMenuItem = new SimpleObjectProperty<>();

    }

    public AccountType getLoginAccountType(){
        return loginAccountType;
    }

    public void setLoginAccountType(AccountType loginAccountType){
        this.loginAccountType = loginAccountType;
    }


    public ObjectProperty<ClientMenuOptions> getClientSelectedMenuItem(){
        return clientSelectedMenuItem;
    }

    public ObjectProperty<AdminMenuOptions> getAdminSelectedMenuItem(){
        return adminSelectedMenuItem;
    }


    public AnchorPane getDashboardView(){
        if (dashboardView == null){
            try {
                dashboardView = new FXMLLoader(getClass().getResource("/Fxml/client/Dashboard.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dashboardView;
    }

    public AnchorPane getAccounts(){
        if (accounts == null){
            try {
                accounts = new FXMLLoader(getClass().getResource("/Fxml/client/Accounts.fxml")).load();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return accounts;
    }

    public AnchorPane getProfile(){
        if (profile == null){
            try {
                profile = new FXMLLoader(getClass().getResource("/Fxml/client/profile.fxml")).load();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return profile;
    }

    public AnchorPane getTransaction() {
        if (transaction == null){
           try{
               transaction = new FXMLLoader(
                       getClass().getResource("/Fxml/client/Transaction.fxml")
               ).load();
           }catch (Exception e){
               e.printStackTrace();
           }
        }
        return transaction;
    }

    public void showLoginWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/login.fxml"));
        createStage(loader);
    }

    public void showClientWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/client/Client.fxml"));
        ClientController clientController = new ClientController();
        loader.setController(clientController);
        createStage(loader);

    }


    public AnchorPane getCreateClient() {
        if (createClient == null){
            try{
                createClient = new FXMLLoader(
                        getClass().getResource("/Fxml/admin/createClient.fxml")
                ).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return createClient;
    }

    public AnchorPane getClientList() {
        if (clientList == null){
            try{
                clientList = new FXMLLoader(
                        getClass().getResource("/Fxml/admin/ClientList.fxml")
                ).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return clientList;
    }
    public AnchorPane getDepositView(){
        if (depositView == null){
            try {
                depositView = new FXMLLoader(getClass().getResource("/Fxml/admin/Deposit.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return depositView;
    }



    public void showAdminWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/admin/Admin.fxml"));
        AdminController adminController = new AdminController();
        loader.setController(adminController);
        createStage(loader);

    }

    public void showCreateClientWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/admin/createClient.fxml"));
        ClientController clientController = new ClientController();
        loader.setController(clientController);
        createStage(loader);

    }





    private void createStage(FXMLLoader loader){
        Scene scene = null;

        try {
            scene = new Scene(loader.load());
        } catch (Exception e) {
           e.printStackTrace();
        }
        Stage stage = new Stage();

        stage.setResizable(false);
        stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/Fxml/images/icon.png"))));
        stage.setTitle("Student Bank");
        stage.setScene(scene);
        stage.show();
    }

    public void closeStage(Stage stage){
        stage.close();
    }
}
