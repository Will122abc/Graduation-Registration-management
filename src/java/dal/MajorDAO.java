/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Major;

/**
 *
 * @author ADMIN
 */
public class MajorDAO extends DBContext {
    
    PreparedStatement st;
    ResultSet rs;
    
    public MajorDAO() {
    }
    
    public List<Major> getMajor() {
        List<Major> list = new ArrayList<>();
        try {
            String sql = """
                         select * from Major
                         """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                int majorID = rs.getInt("major_id");
                String majorname = rs.getString("major_name");
                Major mj = new Major(majorID, majorname);
                list.add(mj);
                
            }
        } catch (Exception e) {
            return null;
        }
        return list;
    }
    public void inseartMajor(Major s){
        try {
            String sql ="""
                        INSERT INTO [dbo].[Major]
                                   ([major_name])
                             VALUES
                                   (?)
                        """;
            st = connection.prepareStatement(sql);
           st.setObject(1, s.getMajor_name());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    
    }
    public boolean checkMajor(String name){
           try {
            String sql = """
                         select major_name from Major
                         where major_name = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, name);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
        }
        return false;
    
    }
    public Major getMajorByID(int id){
        try {
            String sql = """
                        select * from Major
                        where major_id = ?
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            rs = st.executeQuery();
            while (rs.next()) {                
                return new Major(rs.getInt("major_id"), 
                        rs.getString("major_name"));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }
    public void updateMajor(Major s){
        try {
            String sql = """
                         UPDATE [dbo].[Major]
                            SET [major_name] = ?
                          WHERE major_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, s.getMajor_name());
            st.setObject(2, s.getMajorID());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    public void deleteMajor(int id){
        try {
            String sql = """
                         DELETE FROM [dbo].[Major]
                               WHERE major_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
