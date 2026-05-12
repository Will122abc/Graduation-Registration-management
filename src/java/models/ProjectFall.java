/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;

/**
 *
 * @author admin
 */
public class ProjectFall {
    private int project_id;
    private String project_name;
    private String description;
    private int major_id;
    private int account_id;
    private int teacher_id;
    private int request_id;
    private int semester_id;
    private float score;    
    private Date register_time;

    public ProjectFall() {
    }

    public ProjectFall(int project_id, String project_name, String description, int major_id, int account_id, int teacher_id, int request_id, int semester_id, float score, Date register_time) {
        this.project_id = project_id;
        this.project_name = project_name;
        this.description = description;
        this.major_id = major_id;
        this.account_id = account_id;
        this.teacher_id = teacher_id;
        this.request_id = request_id;
        this.semester_id = semester_id;
        this.score = score;
        this.register_time = register_time;
    }

    public ProjectFall(int teacher_id, float score) {
        this.teacher_id = teacher_id;
        this.score = score;
    }
    

    public int getSemester_id() {
        return semester_id;
    }

    public void setSemester_id(int semester_id) {
        this.semester_id = semester_id;
    }



    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

    public int getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }

    public int getTeacher_id() {
        return teacher_id;
    }

    public void setTeacher_id(int teacher_id) {
        this.teacher_id = teacher_id;
    }

    public int getRequest_id() {
        return request_id;
    }

    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public Date getRegister_time() {
        return register_time;
    }

    public void setRegister_time(Date register_time) {
        this.register_time = register_time;
    }
    
    
    
}
