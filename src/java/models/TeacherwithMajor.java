/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author admin
 */
public class TeacherwithMajor {
    private int teacher_id;
    private String teacher_name;
    private String teacher_major;
    private int major_id;
    public TeacherwithMajor() {
    }

    public TeacherwithMajor(int teacher_id, String teacher_name, String teacher_major, int major_id) {
        this.teacher_id = teacher_id;
        this.teacher_name = teacher_name;
        this.teacher_major = teacher_major;
        this.major_id = major_id;
    }

  
    public int getTeacher_id() {
        return teacher_id;
    }

    public void setTeacher_id(int teacher_id) {
        this.teacher_id = teacher_id;
    }

    public String getTeacher_name() {
        return teacher_name;
    }

    public void setTeacher_name(String teacher_name) {
        this.teacher_name = teacher_name;
    }

    public String getTeacher_major() {
        return teacher_major;
    }

    public void setTeacher_major(String teacher_major) {
        this.teacher_major = teacher_major;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

    
}
