/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;

/**
 *
 * @author ADMIN
 */
public class Project_Request {

    private int request_id;
    private String project_name;
    private String project_description;
    private int major_id;
    private int account_id;
    private int semester_id;
    private int status;
    private String reject_reason;
    private Date submit_time;

    public Project_Request() {
    }

    public Project_Request(int request_id, String project_name, String project_description, int major_id, int account_id, int status, Date submit_time,int semester_id ) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.project_description = project_description;
        this.major_id = major_id;
        this.account_id = account_id;
        this.status = status;
        this.submit_time = submit_time;
        this.semester_id = semester_id;
    }

    public Project_Request(int request_id, String project_name, String project_description, int major_id) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.project_description = project_description;
        this.major_id = major_id;
    }

    public Project_Request(String project_name, String project_description, int major_id) {
        this.project_name = project_name;
        this.project_description = project_description;
        this.major_id = major_id;
    }

    public Project_Request(int request_id, String project_name, String project_description, int major_id, int account_id, int semester_id, int status, String reject_reason, Date submit_time) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.project_description = project_description;
        this.major_id = major_id;
        this.account_id = account_id;
        this.semester_id = semester_id;
        this.status = status;
        this.reject_reason = reject_reason;
        this.submit_time = submit_time;
    }

    public Project_Request(int request_id, String project_name, String project_description, int major_id, int semester_id, int status, String reject_reason) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.project_description = project_description;
        this.major_id = major_id;
        this.semester_id = semester_id;
        this.status = status;
        this.reject_reason = reject_reason;
    }

    public int getSemester_id() {
        return semester_id;
    }

    public void setSemester_id(int semester_id) {
        this.semester_id = semester_id;
    }

    public String getReject_reason() {
        return reject_reason;
    }

    public void setReject_reason(String reject_reason) {
        this.reject_reason = reject_reason;
    }

    public int getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }

    public int getRequest_id() {
        return request_id;
    }

    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getProject_description() {
        return project_description;
    }

    public void setProject_description(String project_description) {
        this.project_description = project_description;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getSubmit_time() {
        return submit_time;
    }

    public void setSubmit_time(Date submit_time) {
        this.submit_time = submit_time;
    }

}
