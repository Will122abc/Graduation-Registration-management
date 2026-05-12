/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author admin
 */
public class AccountWithRole {
    private int request_id;
    private int accountId;
    private String accountName;
    private String password;
    private String roleName;
    
    public AccountWithRole() {
    }

    public AccountWithRole(int request_id, int accountId, String accountName, String password, String roleName) {
        this.request_id = request_id;
        this.accountId = accountId;
        this.accountName = accountName;
        this.password = password;
        this.roleName = roleName;
    }

    public AccountWithRole(int accountId, String accountName, String password, String roleName) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.password = password;
        this.roleName = roleName;
    }



    public AccountWithRole(int accountId, String password, String roleName) {
        this.accountId = accountId;
        this.password = password;
        this.roleName = roleName;
    }

    public int getRequest_id() {
        return request_id;
    }

    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }

    public int getAccountId() {
        return accountId;
    }



    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

  
}
