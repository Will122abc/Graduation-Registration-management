/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Semester;

/**
 *
 * @author admin
 */
public class SemesterDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public List<Semester> getAllList() {
        List<Semester> list = new ArrayList<>();
        try {
            String sql = """
                            select * from Registration_Semester
                            """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Semester s = new Semester(rs.getInt("semester_id"),
                        rs.getString("semester_name"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"));
                list.add(s);
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public void inseartSemester(Semester s) {
        try {
            String sql = """
                        INSERT INTO [dbo].[Registration_Semester]
                                    ([semester_name]
                                    ,[start_date]
                                    ,[end_date])
                              VALUES
                                    (?,?,?)
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, s.getSemester_name());
            st.setObject(2, s.getStart_date());
            st.setObject(3, s.getEnd_date());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public void updateSemester(Semester s) {
        try {
            String sql = """
                         UPDATE [dbo].[Registration_Semester]
                            SET [semester_name] = ?
                               ,[start_date] =?
                               ,[end_date] = ?
                          WHERE semester_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, s.getSemester_name());
            st.setObject(2, s.getStart_date());
            st.setObject(3, s.getEnd_date());
            st.setObject(4, s.getSemester_id());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public Semester getSemesterbyId(int id) {
        try {
            String sql = """
                           select * from Registration_Semester
                           where semester_id = ? 
                           """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            rs = st.executeQuery();
            while (rs.next()) {
                return new Semester(rs.getInt("semester_id"),
                        rs.getString("semester_name"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;

    }

    public void deleteSemesterById(int id) {
        try {
            String sql = """
                        DELETE FROM [dbo].[Registration_Semester]
                              WHERE semester_id = ?
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public boolean isSemesterActive(int semester_id) {
        try {
            String sql = """
            SELECT top 1 1 FROM Registration_Semester 
            WHERE semester_id = ? 
            AND start_date <= GETDATE() 
            AND end_date >= GETDATE()
        """;
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, semester_id);
            ResultSet rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
