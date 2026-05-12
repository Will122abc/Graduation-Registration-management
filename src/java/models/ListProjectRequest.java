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
public class ListProjectRequest {
    int account_id;
    private int request_id;
    private String project_name;
    private String leader_code;
    private String leader_name;
    private int status;
    private String reject_reason;
    private Date time;

    public ListProjectRequest() {
    }

    public ListProjectRequest(int request_id, String project_name, String leader_code, String leader_name, int status, String reject_reason, Date time) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.leader_code = leader_code;
        this.leader_name = leader_name;
        this.status = status;
        this.reject_reason = reject_reason;
        this.time = time;
    }

 
    public ListProjectRequest(int request_id, String project_name, String leader_code, String leader_name, int status) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.leader_code = leader_code;
        this.leader_name = leader_name;
        this.status = status;
    }

    public int getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }

    public String getReject_reason() {
        return reject_reason;
    }

    public void setReject_reason(String reject_reason) {
        this.reject_reason = reject_reason;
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

    public String getLeader_code() {
        return leader_code;
    }

    public void setLeader_code(String leader_code) {
        this.leader_code = leader_code;
    }

    public String getLeader_name() {
        return leader_name;
    }

    public void setLeader_name(String leader_name) {
        this.leader_name = leader_name;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }
    
}
