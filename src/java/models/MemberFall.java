/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author admin
 */
public class MemberFall {
    private int prm_id;
    private int project_id;
    private String student_code;
    private String student_name;

    public MemberFall() {
    }

    public MemberFall(int prm_id, int project_id, String student_code, String student_name) {
        this.prm_id = prm_id;
        this.project_id = project_id;
        this.student_code = student_code;
        this.student_name = student_name;
    }

    public int getPrm_id() {
        return prm_id;
    }

    public void setPrm_id(int prm_id) {
        this.prm_id = prm_id;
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
    
}
