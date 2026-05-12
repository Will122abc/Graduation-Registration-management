/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import models.ProjectFall;
import models.Project_Member_Request;

/**
 *
 * @author admin
 */
public class MemberFallDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public void insertMember(String project_name, String description, int major_id, int account_id, int teacher_id,
            int request_id, int semester_id, List<Project_Member_Request> list) {
        try {
            ProjectFallDAO pr = new ProjectFallDAO();
            int id = pr.insertProject(project_name, description, major_id, account_id, teacher_id, request_id, semester_id);
            if (id == -1) {
                return;
            }
            String sql = """
            INSERT INTO [dbo].[Project_Member]
                       ([project_id], [student_code], [full_name])
             VALUES (?, ?, ?)
        """;
            PreparedStatement stInsert = connection.prepareStatement(sql);
            for (Project_Member_Request m : list) {
                stInsert.setInt(1, id);
                stInsert.setString(2, m.getStudent_code());
                stInsert.setString(3, m.getFull_name());
                stInsert.executeUpdate();
            }
        } catch (Exception e) {
            System.err.println( e.getMessage());
            e.printStackTrace();
        }
    }

    public void delelteProjectMemberFall(int request_id) {
        try {
            String sql = """
                         DELETE FROM [dbo].[Project_Member]
                               WHERE project_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, request_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
