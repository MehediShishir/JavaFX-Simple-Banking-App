package com.example.projectbanking;
import javax.swing.JOptionPane;
import javafx.fxml.FXML;

import java.awt.*;

import static com.example.projectbanking.HelloController.str1;

public class MainviewController {
    Account acc = new Account();
    @FXML
    protected void balanceButtonOnAction(){
        Account acc = new Account();
        acc.read(str1);
        String ss = ""+acc.getBalance();
        JOptionPane.showMessageDialog(null,"Your Balance is : "+ ss);
    }
    @FXML
    protected void depositButtonOnAction(){
        Account acc = new Account();
        acc.read(str1);
        double amount = Double.parseDouble(JOptionPane.showInputDialog("Enter Ammount"));
        double previousBalance = acc.getBalance();
        double newBalance = previousBalance+amount;
        acc.setBalance(newBalance);

        acc.save(str1);
    }
    @FXML
    protected void withdrawButtonOnAction(){
        Account acc = new Account();
        acc.read(str1);
        double amount = Double.parseDouble(JOptionPane.showInputDialog("Enter Ammount"));
        acc.read(str1);
        if (acc.getBalance()<amount){
            JOptionPane.showMessageDialog(null,"Your Balance is insufficient");
        }
        else {
            double previousBalance = acc.getBalance();
            double newBalance = previousBalance - amount;
            acc.setBalance(newBalance);
            acc.save(str1);
            JOptionPane.showMessageDialog(null,"SuccessFull");
        }

    }
    @FXML
    protected void transferButtonOnAction(){
        Account acc = new Account();
        acc.read(str1);
        double amount = Double.parseDouble(JOptionPane.showInputDialog("Enter Ammount"));
        acc.read(str1);
        if (acc.getBalance()<amount){
            JOptionPane.showMessageDialog(null,"Your Balance is insufficient");
        }
        else {
            String str2 = JOptionPane.showInputDialog("Enter Username");
            //String str3 = JOptionPane.showInputDialog("Enter AccountNo");
            Account acc2 = new Account();
            acc2.read(str2);
            double acc2bal = acc2.getBalance();
            double acc2newbal = acc2bal+amount;
            acc2.setBalance(acc2newbal);
            acc2.save(str2);

            double previousBalance = acc.getBalance();
            double newBalance = previousBalance - amount;
            acc.setBalance(newBalance);
            acc.save(str1);
            JOptionPane.showMessageDialog(null,"SuccessFull");
        }
    }
}
