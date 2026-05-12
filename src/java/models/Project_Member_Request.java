/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ADMIN
 */
public class Project_Member_Request {
    private int prm_id;
    private int request_id;
    private String student_code;
    private String full_name;
    
   
    public Project_Member_Request() {
    }

    public Project_Member_Request(int prm_id, int request_id, String student_code, String full_name) {
        this.prm_id = prm_id;
        this.request_id = request_id;
        this.student_code = student_code;
        this.full_name = full_name;
    }

    public Project_Member_Request(String student_code, String full_name) {
        this.student_code = student_code;
        this.full_name = full_name;
    }

    public Project_Member_Request(int prm_id, String student_code, String full_name) {
        this.prm_id = prm_id;
        this.student_code = student_code;
        this.full_name = full_name;
    }




    public int getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(int prm_id) {
        this.prm_id = prm_id;
    }

    public int getRequest_id() {
        return request_id;
    }

    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }

    public String getStudent_code() {
        return student_code;
    }

    public void setStudent_code(String student_code) {
        this.student_code = student_code;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

  

   
    
}
