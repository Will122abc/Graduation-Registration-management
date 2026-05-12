/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;
import java.util.List;

/**
 *
 * @author admin
 */
public class ProjectByTeacher {
    private int project_id;
    private String student_code;
    private String major_name;
    private String student_name;
    private String project_name;
    private String description;
    private List<MemberFall>memeber;
    private float score;
    private Date time;
    private int status;

    public ProjectByTeacher() {
    }

    public ProjectByTeacher(int project_id,String student_code, String student_name, String project_name, float score, Date time,int status) {
        this.project_id = project_id;
        this.student_code = student_code;
        this.student_name = student_name;
        this.project_name = project_name;
        this.score = score;
        this.time = time;
        this.status = status;
    }

    public ProjectByTeacher(String student_code, String major_name, String student_name, String project_name, String description, List<MemberFall> memeber, float score, Date time) {
        this.student_code = student_code;
        this.major_name = major_name;
        this.student_name = student_name;
        this.project_name = project_name;
        this.description = description;
        this.memeber = memeber;
        this.score = score;
        this.time = time;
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

    public String getStudent_code() {
        return student_code;
    }

    public void setStudent_code(String student_code) {
        this.student_code = student_code;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public String getMajor_name() {
        return major_name;
    }

    public void setMajor_name(String major_name) {
        this.major_name = major_name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<MemberFall> getMemeber() {
        return memeber;
    }

    public void setMemeber(List<MemberFall> memeber) {
        this.memeber = memeber;
    }
    
}
