/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.sql.Date;


/**
 *
 * @author admin
 */
public class Semester {
    private int semester_id;
    private String semester_name;
    private Date start_date;
    private Date end_date;

    public Semester() {
    }

    public Semester(int semester_id, String semester_name, Date start_date, Date end_date) {
        this.semester_id = semester_id;
        this.semester_name = semester_name;
        this.start_date = start_date;
        this.end_date = end_date;
    }

    public Semester(String semester_name, Date start_date, Date end_date) {
        this.semester_name = semester_name;
        this.start_date = start_date;
        this.end_date = end_date;
    }

    public int getSemester_id() {
        return semester_id;
    }

    public void setSemester_id(int semester_id) {
        this.semester_id = semester_id;
    }

    public String getSemester_name() {
        return semester_name;
    }

    public void setSemester_name(String semester_name) {
        this.semester_name = semester_name;
    }

    public Date getStart_date() {
        return start_date;
    }

    public void setStart_date(Date start_date) {
        this.start_date = start_date;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }
    
}
