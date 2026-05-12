/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ADMIN
 */
public class Teachers {

    private int teacherId;
    private String teacherCode;
    private String fullName;
    private String phone;
    private String email;
    private String description;
    private int max_project;
    private int accountId;
    private int majorId;
    private int campusId;
    private String password;

    public Teachers() {
    }

    public Teachers(int teacherId, String teacherCode, String fullName, String phone, String email, String description, int max_project, int accountId, int majorId, int campusId) {
        this.teacherId = teacherId;
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.max_project = max_project;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
    }

    public Teachers(int teacherId, String teacherCode, String fullName, String phone, String email, String description, int accountId, int majorId, int campusId) {
        this.teacherId = teacherId;
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
    }

    public Teachers(int teacherId, String teacherCode, String fullName, String phone, String email, String description, int max_project, int accountId, int majorId, int campusId,String password) {
        this.teacherId = teacherId;
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.max_project = max_project;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
        this.password = password;
    }

    public Teachers(String teacherCode, String fullName, String phone, String email, String description, int max_project, int accountId, int majorId, int campusId) {
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.max_project = max_project;
        this.accountId = accountId;
        this.majorId = majorId;
        this.campusId = campusId;
    }

    public Teachers(String teacherCode, String fullName, String phone, String email, String description, int max_project, int majorId, int campusId) {
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.max_project = max_project;
        this.majorId = majorId;
        this.campusId = campusId;
    }

    public Teachers(String teacherCode, String fullName, String phone, String email, String description, int accountId,int max_project) {
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
        this.accountId = accountId;
        this.max_project = max_project;
    }

    public Teachers( String teacherCode, String fullName, String phone, String email, String description,int accountId) {
       
        this.teacherCode = teacherCode;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.description = description;
         this.accountId = accountId;
    }
    
    

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    

    public int getMax_project() {
        return max_project;
    }

    public void setMax_project(int max_project) {
        this.max_project = max_project;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherCode() {
        return teacherCode;
    }

    public void setTeacherCode(String teacherCode) {
        this.teacherCode = teacherCode;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
