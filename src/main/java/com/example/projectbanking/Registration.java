package com.example.projectbanking;

import java.io.FileWriter;

public class Registration implements SaveToFile{
    private String name;
    private String username;
    private String email;
    private String phonenumber;
    private String accounttype;
    public Registration(){

    }
    public Registration(String name, String username,String email, String phonenumber, String accounttype) {
        this.name = name;
        this.username = username;
        this.email = email;
        this.phonenumber = phonenumber;
        this.accounttype = accounttype;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getAccounttype() {
        return accounttype;
    }

    public void setAccounttype(String accounttype) {
        this.accounttype = accounttype;
    }

    public void save(String filePath){
        try {
            FileWriter fileWriter = new FileWriter(filePath,true);
            fileWriter.write(name+"\n"+
                    this.username+"\n"+
                    email+"\n"+
                    phonenumber+"\n"+
                    accounttype+"\n");
            fileWriter.close();
        }
        catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}
