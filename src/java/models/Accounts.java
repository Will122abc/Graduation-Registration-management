/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ADMIN
 */
public class Accounts {
    private int accountId;
    private String username;
    private String password;
    private int roleId;
    private String roleName; 
    
    public Accounts() {
    }

    public Accounts(int accountId, String password) {
        this.accountId = accountId;
        this.password = password;
    }

    public Accounts(int accountId, String username, String password, int roleId) {
        this.accountId = accountId;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
    }

 


    public Accounts(int accountId, String password, int roleId) {
        this.accountId = accountId;
        this.password = password;
        this.roleId = roleId;
    }

    public Accounts(int accountId, String username, String password, int roleId, String roleName) {
        this.accountId = accountId;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
    

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

   
    

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

   

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

 
}
