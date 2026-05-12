/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author admin
 */
public class ListProject {
    private int project_id;
    private int account_id;
    private String student_code;
    private String fullname;
    private String project_name;
    private String teacher_name;
    private int status;

    public ListProject() {
    }

    public ListProject(int project_id, int account_id, String student_code, String fullname, String project_name, String teacher_name,int status) {
        this.project_id = project_id;
        this.account_id = account_id;
        this.student_code = student_code;
        this.fullname = fullname;
        this.project_name = project_name;
        this.teacher_name = teacher_name;
        this.status = status;
    }

    public ListProject(int project_id, int account_id, String student_code, String fullname, String project_name, String teacher_name) {
        this.project_id = project_id;
        this.account_id = account_id;
        this.student_code = student_code;
        this.fullname = fullname;
        this.project_name = project_name;
        this.teacher_name = teacher_name;
    }

    public ListProject(String student_code, String fullname, String project_name, String teacher_name) {
        this.student_code = student_code;
        this.fullname = fullname;
        this.project_name = project_name;
        this.teacher_name = teacher_name;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public int getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }

   

    public String getStudent_code() {
        return student_code;
    }

    public void setStudent_code(String student_code) {
        this.student_code = student_code;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getTeacher_name() {
        return teacher_name;
    }

    public void setTeacher_name(String teacher_name) {
        this.teacher_name = teacher_name;
    }

}
