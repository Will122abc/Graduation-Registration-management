/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Project_Member_Request;
import models.Project_Request;

/**
 *
 * @author admin
 */
public class MemberRequestDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public void insertMember(String project_name,
            String description,
            int major_id,
            int account_id,
            int semester_id, 
            String[] memberCodes,
            String[] memberNames) {
        try {
            ProjectRequestDAO pr = new ProjectRequestDAO();
            int id = pr.insertProject(project_name, description, major_id, account_id, semester_id); 
            if (id == -1) {
                return;
            }
            String sql = """
                     INSERT INTO [dbo].[Project_Request_Member]
                                ([request_id]
                                ,[student_code]
                                ,[full_name])
                          VALUES
                                (?,?,?)
                     """;
            PreparedStatement st = connection.prepareStatement(sql);
            for (int i = 0; i < memberCodes.length; i++) {
                if (memberCodes[i] != null && !memberCodes[i].trim().isEmpty()) {
                    st.setInt(1, id);
                    st.setString(2, memberCodes[i]);
                    st.setString(3, memberNames[i]);
                    st.executeUpdate();
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void updateMemberList(List<Project_Member_Request> list) {
        try {
            String sql = """
            UPDATE Project_Request_Member
            SET student_code = ?,
                full_name = ?
            WHERE prm_id = ?
        """;
            PreparedStatement st = connection.prepareStatement(sql);
            for (Project_Member_Request m : list) {
                st.setString(1, m.getStudent_code());
                st.setString(2, m.getFull_name());
                st.setInt(3, m.getPrm_id());
                st.executeUpdate();
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public List<Project_Member_Request> getMembersByRequestId(int request_id) {
        List<Project_Member_Request> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Project_Request_Member WHERE request_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, request_id);
            rs = st.executeQuery();
            while (rs.next()) {
                Project_Member_Request m = new Project_Member_Request(
                        rs.getString("student_code"),
                        rs.getString("full_name")
                );
                list.add(m);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public void deleteProjectMemberRequest(int request_id) {
        try {
            String sql = """
                         DELETE FROM [dbo].[Project_Request_Member]
                               WHERE request_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, request_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }
}
