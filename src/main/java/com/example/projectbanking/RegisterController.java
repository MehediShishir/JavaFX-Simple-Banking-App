package com.example.projectbanking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class RegisterController extends Account{


    @FXML
    private TextField firstnameTextField;
    @FXML
    private Label registrationMsgLabel;
    @FXML
    private TextField lastnameTextfield;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField phoneTextField;
    @FXML
    private TextField emailTextField;
    @FXML
    private TextField confirmpasswordPasswordField;
    @FXML
    private TextField accountTypeTextField;
    /*public void save(String filePath){
        try {
            FileWriter fileWriter = new FileWriter(filePath,true);
            fileWriter.write(firstnameTextField.getText()+" "+lastnameTextfield.getText()+"\n"+
                    usernameTextField.getText()+"\n"+
                    phoneTextField.getText()+"\n"+
                    emailTextField.getText()+"\n"+
                    confirmpasswordPasswordField.getText()+"\n"+
                    accountTypeTextField.getText()+"\n"+
                    "00"+"\n");
            fileWriter.close();
        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }*/
    @FXML
    protected void registerButtonOnAction() {
        /*FileWriter fileWriter = new FileWriter("accountholders.txt",true);
        fileWriter.write(firstnameTextField.getText()+" "+lastnameTextfield.getText()+"\n"+
                usernameTextField.getText()+"\n"+
                phoneTextField.getText()+"\n"+
                emailTextField.getText()+"\n"+
                confirmpasswordPasswordField.getText()+"\n"+
                accountTypeTextField.getText()+"\n"+
                "00"+"\n");
            fileWriter.close();*/
        if(firstnameTextField.getText()==null||lastnameTextfield.getText()==null||usernameTextField.getText()==null||phoneTextField.getText()==null||emailTextField.getText()==null||confirmpasswordPasswordField.getText()==null||accountTypeTextField.getText()==null){
            registrationMsgLabel.setText("PLease check all the fields");
        }
        else {
            if(new File(usernameTextField.getText()).exists()){
                registrationMsgLabel.setText("PLease use another username");
            }
            else {
                registrationMsgLabel.setText("Successfull");
                Account account = new Account(firstnameTextField.getText()+" "+lastnameTextfield.getText(),usernameTextField.getText(),emailTextField.getText(),phoneTextField.getText(),accountTypeTextField.getText(),confirmpasswordPasswordField.getText());
                account.save(usernameTextField.getText());
                //save(usernameTextField.getText());
            }
        }
        //save("accountholders.txt");

    }
    @FXML
    public AnchorPane motherAnchorPane;
    public void closeButtonOnAction(ActionEvent event) {
        Stage stage = new Stage();
        stage=(Stage) motherAnchorPane.getScene().getWindow();
        stage.close();
    }
}

