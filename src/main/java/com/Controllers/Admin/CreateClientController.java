package com.Controllers.Admin;

import com.Models.DatabaseCon;
import com.Models.Model;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.time.LocalDate;
import java.util.Random;
import java.util.ResourceBundle;

public class CreateClientController implements Initializable {
    @FXML
    private CheckBox ch_acc_box;

    @FXML
    private TextField ch_amount_fld;

    @FXML
    private Button create_client_Btn;

    @FXML
    private Label error_lbl;

    @FXML
    private TextField fName;

    @FXML
    private TextField lName;

    @FXML
    private CheckBox pAddress_box;

    @FXML
    private Label pAddress_lbl;

    @FXML
    private PasswordField password;

    @FXML
    private CheckBox sv_acc_box;

    @FXML
    private TextField sv_amount_fld;

    private String payeeAddress;
    private boolean createCheckingAccountFlag = false;
    private boolean createSavingAccountFlag = false;





    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        create_client_Btn.setOnAction(event -> createClient());
        pAddress_box.selectedProperty().addListener(((observableValue, oldVal,newVal) ->{
            if (newVal){
                payeeAddress = createPayeeAddress();
                onCreatePayeeAddress();
            }
        } ));
        ch_acc_box.selectedProperty().addListener(((observableValue, oldVal,newVal) ->{
            if (newVal){
                createCheckingAccountFlag = true;
            }
        } ));
        sv_acc_box.selectedProperty().addListener(((observableValue, oldVal,newVal) ->{
            if (newVal){
                createSavingAccountFlag = true;
            }
        } ));


    }
//    sv_amount_fld
    private void createAccount(String accountType){


//        Generate Account Number
        String firstSection = "3201";
        String lastSection = Integer.toString((new Random()).nextInt(999) + 1000);
        String accountNumber = firstSection +" "+ lastSection;
//        create checking account
        if (accountType.equals("Checking")){
            double balance = Double.parseDouble(ch_amount_fld.getText());
            Model.getInstance().getDatabaseCon().createCheckingAccount(payeeAddress,accountNumber,10,balance);
        }else{
            double balance = Double.parseDouble(sv_amount_fld.getText());
            Model.getInstance().getDatabaseCon().createSavingAccount(payeeAddress,accountNumber,2000,balance);
        }
    }

    private void createClient(){
        if (createCheckingAccountFlag){
            createAccount("Checking");
        }
        if (createSavingAccountFlag){
            createAccount("Saving");
        }

//        create client
        String fname = fName.getText();
        String lname = lName.getText();
        String pass = password.getText();
        Model.getInstance().getDatabaseCon().createClient(fname,lname,payeeAddress,pass,LocalDate.now());
        error_lbl.setStyle("-fx-text-fill: green");
        error_lbl.setText("Client created Successfully!");
        emptyFields();

    }

    private void onCreatePayeeAddress(){
        if (fName.getText() != null & lName.getText() != null){
            pAddress_lbl.setText(payeeAddress);
        }
    }


    private String createPayeeAddress(){
        int id = Model.getInstance().getDatabaseCon().getLastClientID() +1;
        char fChar = Character.toLowerCase(fName.getText().charAt(0));
        return "@"+fChar+lName.getText()+id;
    }



    private void emptyFields(){
        fName.setText("");
        lName.setText("");
        password.setText("");
        pAddress_lbl.setText("");
        sv_amount_fld.setText("");
        ch_amount_fld.setText("");
        pAddress_box.setSelected(false);
        sv_acc_box.setSelected(false);
        ch_acc_box.setSelected(false);
    }
}
