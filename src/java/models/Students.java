/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Students {

    private int studentId;
    private String studentCode;
    private String fullName;
    private String phone;
    private String email;
    private int accountId;
    private int majorId;
    private int campusId;
    private String password;
    

    public Students() {
    }

    public Students(int studentId, String studentCode, String fullName,
            String phone, String email,
            int accountId, int majorId, int campusId,String password) {
        this.studentId = studentId;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
        this.password = password;
    }

    public Students(String studentCode, String fullName, String phone, String email, int accountId) {
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.accountId = accountId;
    }

    public Students(String fullName, String phone, String email, int accountId) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.accountId = accountId;
    }

    public Students(int studentId, String studentCode, String fullName, String phone, String email, int accountId, int majorId, int campusId) {
        this.studentId = studentId;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }




    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getMajorId() {
        return majorId;
    }

    public void setMajorId(int majorId) {
        this.majorId = majorId;
    }

    public int getCampusId() {
        return campusId;
    }

    public void setCampusId(int campusId) {
        this.campusId = campusId;
    }
}
