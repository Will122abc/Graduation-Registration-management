/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.List;



/**
 *
 * @author admin
 */
public class ProjectRequestDetail {
    private int request_id;
    private String project_name;
    private String description;
    private int major;
    private String reject_reason;
    private int ststus;
    private int semester;
    
    private List<Project_Member_Request> members;
   
    public ProjectRequestDetail() {
    }

    public ProjectRequestDetail(String project_name, String description, int major, List<Project_Member_Request> members) {
        this.project_name = project_name;
        this.description = description;
        this.major = major;
        this.members = members;
    }


    public ProjectRequestDetail(int request_id, String project_name, String description, int major, String reject_reason, int ststus, int semester) {
        this.request_id = request_id;
        this.project_name = project_name;
        this.description = description;
        this.major = major;
        this.reject_reason = reject_reason;
        this.ststus = ststus;
        this.semester = semester;
    }
    
    

    public ProjectRequestDetail(String project_name, String description, int major, String reject_reason, List<Project_Member_Request> members) {
        this.project_name = project_name;
        this.description = description;
        this.major = major;
        this.reject_reason = reject_reason;
        this.members = members;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getReject_reason() {
        return reject_reason;
    }

    public void setReject_reason(String reject_reason) {
        this.reject_reason = reject_reason;
    }

    public int getStstus() {
        return ststus;
    }

    public void setStstus(int ststus) {
        this.ststus = ststus;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMajor() {
        return major;
    }

    public void setMajor(int major) {
        this.major = major;
    }

    public List<Project_Member_Request> getMembers() {
        return members;
    }

    public void setMembers(List<Project_Member_Request> members) {
        this.members = members;
    }
    

   

   
    
}
