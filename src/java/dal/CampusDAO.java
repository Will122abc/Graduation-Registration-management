/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Campus;

/**
 *
 * @author ADMIN
 */
public class CampusDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public CampusDAO() {
    }

    public List<Campus> getCampus() {
        List<Campus> list = new ArrayList<>();
        try {
            String sql = """
                         select * from Campus
                         """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                int campusId = rs.getInt("campus_id");
                String campusname = rs.getString("campus_name");
                Campus mj = new Campus(campusId, campusname);
                list.add(mj);

            }
        } catch (Exception e) {
            return null;
        }
        return list;
    }

    public void inseartCampus(Campus s) {
        try {
            String sql = """
                        INSERT INTO [dbo].[Campus]
                                   ([campus_name])
                             VALUES
                                   (?)
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, s.getCampus_name());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public void updateCampus(Campus s) {
        try {
            String sql = """
                         UPDATE [dbo].[Campus]
                            SET [campus_name] = ?
                          WHERE campus_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, s.getCampus_name());
            st.setObject(2, s.getCampusID());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public void deleteCampus(int id) {
        try {
            String sql = """
                  DELETE FROM [dbo].[Campus]
                              WHERE campus_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }
    public Campus getCampusById(int id){
        try {
            String sql = """
                         select * from Campus
                         where campus_id =?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            rs = st.executeQuery();
            if(rs.next()){
            return new Campus(rs.getInt("campus_id"), 
                    rs.getString("campus_name"));
            }
        } catch (Exception e) {
        }
        return null;
    }
    public boolean checkCampus(String name){
        try {
            String sql ="""
                        select campus_name from Campus
                        where campus_name =?
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, name);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }
}
