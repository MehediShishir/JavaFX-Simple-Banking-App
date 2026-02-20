package com.example.projectbanking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class HelloController {
    public static String str1;
    @FXML
    private Button loginButton;
    @FXML
    private Label loginMsgLabel;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField enterPasswordField;

    @FXML
    protected void loginButtonOnAction(ActionEvent ae) throws IOException {
        /*if(usernameTextField.getText()==null || enterPasswordField.getText()==null){
            loginMsgLabel.setText("Please check fields");
        }
        else{
            File file = new File("C:\\Users\\SHISHIR\\OneDrive\\Desktop\\dasdasd");
            String[] files = file.list();
            for(int i=0;i< files.length;i++){
                if (usernameTextField.getText()==files[i]){
                    Account account = new Account();
                    account.read(files[i]);
                    if(account.getPassword()==enterPasswordField.getText()){
                        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
                        Parent root;
                        Stage stage = new Stage();
                        root = fxmlLoader.load();
                        stage.setTitle("Register");
                        stage.setScene(new Scene(root));
                        stage.show();
                    }
                }
            }
        }*/

        /*FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
        Parent root;
        Stage stage = new Stage();
        root = fxmlLoader.load();
        stage.setTitle("Register");
        stage.setScene(new Scene(root));
        stage.show();*/

        /*FileReader fileReader = new FileReader("accountholders.txt");
        Scanner fsc = new Scanner(fileReader);
        while (fsc.hasNext()){
            String name = fsc.nextLine();
            String password = fsc.nextLine();
            if (name.equalsIgnoreCase(usernameTextField.getText()) && password.equals(enterPasswordField.getText())){
                loginMsgLabel.setText("Log in successfull");
            }
            else loginMsgLabel.setText("Something went wrong");
        }*/
        if(usernameTextField.getText()==null || enterPasswordField.getText()==null){
            loginMsgLabel.setText("Please check fields");
        }
        else {
            try{
                String s = usernameTextField.getText();
                FileReader fileReader = new FileReader(s);
                Account account = new Account();
                account.read(usernameTextField.getText());
                if(account.getPassword().equals(enterPasswordField.getText())){
                    str1 = usernameTextField.getText();
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
                    Parent root;
                    Stage stage = new Stage();
                    root = fxmlLoader.load();
                    stage.setTitle("Register");
                    stage.setScene(new Scene(root));
                    stage.show();
                }
                else loginMsgLabel.setText("Wrong password");
            }
            catch(Exception ex){
                System.out.println(ex.getMessage());
                loginMsgLabel.setText("Username not found");
            }
        }


    }

    @FXML
    private Button signupButton;

    @FXML
    protected void signupButtonOnAction(ActionEvent e) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("register.fxml"));
        Parent root;
        Stage stage = new Stage();
        root = fxmlLoader.load();
        stage.setTitle("Register");
        stage.setScene(new Scene(root));
        stage.show();
    }
}