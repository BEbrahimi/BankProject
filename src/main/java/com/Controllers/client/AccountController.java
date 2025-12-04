package com.Controllers.client;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AccountController {
    @FXML
    private TextField amount_to_ch;

    @FXML
    private TextField amount_to_sv;

    @FXML
    private Label ch_Tran_limit;

    @FXML
    private Label ch_acc_bal;

    @FXML
    private Label ch_acc_date;

    @FXML
    private Label ch_acc_num;

    @FXML
    private Label sv_acc_bal;

    @FXML
    private Label sv_acc_date;

    @FXML
    private Label sv_acc_limit;

    @FXML
    private Label sv_acc_num;

    @FXML
    private Button trans_to_ch_btn;

    @FXML
    private Button trans_to_sv_btn;
}
