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
public class ViewStudentProject {

    private String project_name;
    private String major_project;
    private String teacher_code;
    private String teacher_name;
    private String phone;
    private String email;
    private String description_teacher;
    private String description_project;
    private List<MemberFall> member;
    private float score;
    private String semester;
    private int status;

    public ViewStudentProject() {
    }

    public ViewStudentProject(String project_name, String major_project, String teacher_code, String teacher_name, String phone, String email, String description_teacher, String description_project, List<MemberFall> member, float score, String semester) {
        this.project_name = project_name;
        this.major_project = major_project;
        this.teacher_code = teacher_code;
        this.teacher_name = teacher_name;
        this.phone = phone;
        this.email = email;
        this.description_teacher = description_teacher;
        this.description_project = description_project;
        this.member = member;
        this.score = score;
        this.semester = semester;
    }

    public ViewStudentProject(String project_name, String major_project, String teacher_code, String teacher_name, String phone, String email, String description_teacher, String description_project, float score, String semester) {
        this.project_name = project_name;
        this.major_project = major_project;
        this.teacher_code = teacher_code;
        this.teacher_name = teacher_name;
        this.phone = phone;
        this.email = email;
        this.description_teacher = description_teacher;
        this.description_project = description_project;
        this.score = score;
        this.semester = semester;
    }

    public ViewStudentProject(String project_name, String major_project, String description_project,  String semester,float score,int status) {
        this.project_name = project_name;
        this.major_project = major_project;
        this.description_project = description_project;
        this.semester = semester;
        this.score = score;
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
    

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getMajor_project() {
        return major_project;
    }

    public void setMajor_project(String major_project) {
        this.major_project = major_project;
    }

    public String getTeacher_code() {
        return teacher_code;
    }

    public void setTeacher_code(String teacher_code) {
        this.teacher_code = teacher_code;
    }

    public String getTeacher_name() {
        return teacher_name;
    }

    public void setTeacher_name(String teacher_name) {
        this.teacher_name = teacher_name;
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

    public String getDescription_teacher() {
        return description_teacher;
    }

    public void setDescription_teacher(String description_teacher) {
        this.description_teacher = description_teacher;
    }

    public String getDescription_project() {
        return description_project;
    }

    public void setDescription_project(String description_project) {
        this.description_project = description_project;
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

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }
    

    


}
