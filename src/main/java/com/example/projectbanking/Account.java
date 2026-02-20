package com.example.projectbanking;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;



public class Account extends Registration implements SaveToFile,ReadFromFile{
    static int accono = 123000;
    private int accountnumber;
    private double balance;
    private String password;

    public Account(String name, String username,  String email, String phonenumber, String accounttype,String password) {
        super(name, username,  email, phonenumber, accounttype);
        this.password=password;
        this.accountnumber = Integer.parseInt(phonenumber);
        this.balance=0;

    }
    public Account(){

    }
    public Account(String name, String username,  String email, String phonenumber, String accounttype,String password, int accountnumber, double balance) {
        super(name, username, email, phonenumber, accounttype);
        this.password=password;
        this.accountnumber = accountnumber;
        this.balance = balance;
    }

    public int getAccountnumber() {

        return accountnumber;
    }
    public void setAccountnumber(int accountnumber) {
        this.accountnumber=accountnumber;
    }
    public double getBalance() {

        return balance;
    }

    public String getPassword() {

        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double setBalance(double balance) {
        this.balance = balance;
        return balance;
    }
    public void save(String username){
        try {
            FileWriter fileWriter = new FileWriter(username);
            fileWriter.write(super.getName()+"\n"+
                    super.getUsername()+"\n"+
                    super.getPhonenumber()+"\n"+
                    super.getEmail()+"\n"+
                    super.getAccounttype()+"\n"+
                    this.password+"\n"+
                    this.accountnumber+"\n"+
                    this.balance+"\n");
            fileWriter.close();
        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }
    public void read(String username){
        try {
            FileReader fileReader = new FileReader(username);
            Scanner fsc = new Scanner(fileReader);
            while(fsc.hasNext()){
                //Account account= new Account(fsc.nextLine(),fsc.nextLine(),fsc.nextLine(),fsc.nextLine(),fsc.nextLine(),fsc.nextLine(),Integer.parseInt(fsc.nextLine()),Double.parseDouble(fsc.nextLine()));
                super.setName(fsc.nextLine());
                super.setUsername(fsc.nextLine());
                super.setPhonenumber(fsc.nextLine());
                super.setEmail(fsc.nextLine());
                super.setAccounttype(fsc.nextLine());
                setPassword(fsc.nextLine());
                setAccountnumber(Integer.parseInt(fsc.nextLine()));
                setBalance(Double.parseDouble(fsc.nextLine()));
            }
        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}
