/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Campus {

    private int campusID;
    private String campus_name;

    public Campus() {
    }

    public Campus(String campus_name) {
        this.campus_name = campus_name;
    }

    public Campus(int campusID, String campus_name) {
        this.campusID = campusID;
        this.campus_name = campus_name;
    }

    public int getCampusID() {
        return campusID;
    }

    public void setCampusID(int campusID) {
        this.campusID = campusID;
    }

    public String getCampus_name() {
        return campus_name;
    }

    public void setCampus_name(String campus_name) {
        this.campus_name = campus_name;
    }
 
}
