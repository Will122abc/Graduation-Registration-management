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
public class ProjectFallDetail {
   
    private int project_id;
    private String project_name;
    private String major;
    private int major_id;
    private int teacher_id;
    private String teacher_name;
    private String description;
    List<MemberFall> member;
    private float score;

    public ProjectFallDetail() {
    }

    public ProjectFallDetail(int project_id, String project_name, String major, int teacher_id, String teacher_name, String description, List<MemberFall> member, float score) {
        this.project_id = project_id;
        this.project_name = project_name;
        this.major = major;
        this.teacher_id = teacher_id;
        this.teacher_name = teacher_name;
        this.description = description;
        this.member = member;
        this.score = score;
    }

    public ProjectFallDetail(int project_id, String project_name, String major, int major_id, int teacher_id, String teacher_name, String description, List<MemberFall> member, float score) {
        this.project_id = project_id;
        this.project_name = project_name;
        this.major = major;
        this.major_id = major_id;
        this.teacher_id = teacher_id;
        this.teacher_name = teacher_name;
        this.description = description;
        this.member = member;
        this.score = score;
    }
    

    public ProjectFallDetail(int project_id, int teacher_id, float score) {
        this.project_id = project_id;
        this.teacher_id = teacher_id;
        this.score = score;
    }

    public int getTeacher_id() {
        return teacher_id;
    }

    public void setTeacher_id(int teacher_id) {
        this.teacher_id = teacher_id;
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

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getTeacher_name() {
        return teacher_name;
    }

    public void setTeacher_name(String teacher_name) {
        this.teacher_name = teacher_name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<MemberFall> getMember() {
        return member;
    }

    public void setMember(List<MemberFall> member) {
        this.member = member;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

}
