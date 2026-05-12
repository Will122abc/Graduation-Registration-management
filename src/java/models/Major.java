/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Major {

    private int majorID;
    private String major_name;

    public Major() {
    }

    public Major(String major_name) {
        this.major_name = major_name;
    }

    public Major(int majorID, String major_name) {
        this.majorID = majorID;
        this.major_name = major_name;
    }

    public int getMajorID() {
        return majorID;
    }

    public void setMajorID(int majorID) {
        this.majorID = majorID;
    }

    public String getMajor_name() {
        return major_name;
    }

    public void setMajor_name(String major_name) {
        this.major_name = major_name;
    }

}
