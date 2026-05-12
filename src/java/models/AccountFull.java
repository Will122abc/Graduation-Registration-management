/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


public class AccountFull {
    private int account_id;
    private String username;
    private String password;
    private String role_name;
    private String code;
    private String full_name;
    private String phone;
    private String email;
    private String major;
    private String campus;
     private String description;
     private int max_project;

    public AccountFull() {
    }

    public AccountFull(int account_id, String username, String password, String role_name, String code, String full_name, String phone, String email, String major, String campus, String description) {
        this.account_id = account_id;
        this.username = username;
        this.password = password;
        this.role_name = role_name;
        this.code = code;
        this.full_name = full_name;
        this.phone = phone;
        this.email = email;
        this.major = major;
        this.campus = campus;
        this.description = description;
    }

    public AccountFull(String username, String password, String role_name, String code, String full_name, String phone, String email, String major, String campus, String description,int max_project) {
        this.username = username;
        this.password = password;
        this.role_name = role_name;
        this.code = code;
        this.full_name = full_name;
        this.phone = phone;
        this.email = email;
        this.major = major;
        this.campus = campus;
        this.description = description;
        this.max_project = max_project;
    }


    public AccountFull(String username, String password, String role_name, String code, String full_name, String phone, String email, String major, String campus) {
        this.username = username;
        this.password = password;
        this.role_name = role_name;
        this.code = code;
        this.full_name = full_name;
        this.phone = phone;
        this.email = email;
        this.major = major;
        this.campus = campus;
    }

    public int getMax_project() {
        return max_project;
    }

    public void setMax_project(int max_project) {
        this.max_project = max_project;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    
    public int getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole_name() {
        return role_name;
    }

    public void setRole_name(String role_name) {
        this.role_name = role_name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getCampus() {
        return campus;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }
    
}
