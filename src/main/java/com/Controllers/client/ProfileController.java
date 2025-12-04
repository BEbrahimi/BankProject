package com.Controllers.client;

import com.Models.DatabaseCon;
import com.Models.Model;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ResourceBundle;

public class ProfileController implements Initializable {
    @FXML
    private Button btn_update;

    @FXML
    private Button chooseFileButton;

    @FXML
    private Label fullName;

    @FXML
    private Label imageName;

    @FXML
    private ImageView profileImageView;

    @FXML
    private TextField txtLName;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txt_pAddress;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        profileData();

        double radius = Math.min(profileImageView.getFitWidth(),profileImageView.getFitHeight()) /2;
        Circle clip = new Circle(radius,radius,radius);
        profileImageView.setClip(clip);
        profileImageView.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0.5, 0, 4);");

        chooseFileButton.setOnAction(event -> chooseImageFile());
        btn_update.setOnAction(event -> updateProfile());


    }


    private void chooseImageFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Profile Image");

        // فقط فایل‌های عکس
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(null);

        if (selectedFile != null) {

            try {
                // ---------------------------------------------------------
                // 1) مسیر ذخیره عکس داخل پروژه
                // ---------------------------------------------------------
                String destinationFolder = "src/main/resources/FXML/images/";

                // اگر فولدر وجود ندارد می‌سازد
                File folder = new File(destinationFolder);
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                // ---------------------------------------------------------
                // 2) فایل مقصد = پوشه + نام فایل
                // ---------------------------------------------------------
                File destinationFile = new File(destinationFolder + selectedFile.getName());

                // ---------------------------------------------------------
                // 3) کپی کردن عکس به فولدر پروژه
                // ---------------------------------------------------------
                Files.copy(
                        selectedFile.toPath(),
                        destinationFile.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );

                // ---------------------------------------------------------
                // 4) نمایش عکس در ImageView
                // ---------------------------------------------------------
                Image image = new Image(destinationFile.toURI().toString());
                profileImageView.setImage(image);

                // ---------------------------------------------------------
                // 5) ذخیره فقط نام فایل + پسوند
                // ---------------------------------------------------------
                imageName.setText(selectedFile.getName());

            } catch (IOException e) {
                e.printStackTrace();
                imageName.setText("Error saving file!");
            }

        } else {
            imageName.setText("No file selected");
        }
    }



    private void profileData(){
        txtName.textProperty().bindBidirectional(Model.getInstance().getClient().firstNameProperty());
        txtLName.textProperty().bindBidirectional(Model.getInstance().getClient().lastNameProperty());
        txt_pAddress.textProperty().bind(Model.getInstance().getClient().pAddressProperty());
        imageName.textProperty().bind(Model.getInstance().getClient().imageViewProperty());
        fullName.textProperty().bind(Bindings.concat(Model.getInstance().getClient().firstNameProperty(), " ",Model.getInstance().getClient().lastNameProperty() ));

    }
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    private void updateProfile(){
        String oldPayee = txt_pAddress.getText();
        String newPayee = txt_pAddress.getText();

        String fName = txtName.getText();
        String lName = txtLName.getText();
        String imageName ="text";

        boolean result = DatabaseCon.updateProfileTable(oldPayee,fName,lName,newPayee,imageName);

        if (result){
            showAlert("Success","Profile updated");
        }else{
            showAlert("Error"," Update Failed");
        }
    }

}














