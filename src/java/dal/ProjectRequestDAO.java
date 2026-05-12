package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.ListProjectRequest;
import models.ProjectRequestDetail;
import models.Project_Member_Request;
import models.Project_Request;
import java.sql.Statement;

public class ProjectRequestDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public int insertProject(String project_name,
            String description,
            int major_id,
            int account_id,
            int semester_id) {
        try {
            String sql = """
                     INSERT INTO [dbo].[Project_Request]
                                ([project_name]
                                ,[project_description]
                                ,[major_id]
                                ,[account_id]
                                ,[semester_id])          
                          VALUES (?, ?, ?, ?, ?)
                     """;
            PreparedStatement st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            st.setString(1, project_name);
            st.setString(2, description);
            st.setInt(3, major_id);
            st.setInt(4, account_id);
            st.setInt(5, semester_id);
            st.executeUpdate();

            ResultSet rs = st.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return -1;
    }

    public List<ListProjectRequest> getProjectByID(int account_id) {
        List<ListProjectRequest> list = new ArrayList<>();
        try {
            String sql = """
                SELECT p.request_id, p.project_name, p.status,
                       s.student_code, s.full_name
                FROM Project_Request p
                JOIN Student s ON p.account_id = s.account_id
                WHERE p.account_id = ?
            """;
            st = connection.prepareStatement(sql);
            st.setInt(1, account_id);
            rs = st.executeQuery();
            while (rs.next()) {
                ListProjectRequest prj = new ListProjectRequest(
                        rs.getInt("request_id"),
                        rs.getString("project_name"),
                        rs.getString("student_code"),
                        rs.getString("full_name"),
                        rs.getInt("status")
                );
                list.add(prj);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public Project_Request getProjectByid(int request_id) {
        try {
            String sql = "SELECT * FROM Project_Request WHERE request_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, request_id);
            rs = st.executeQuery();
            if (rs.next()) {
                return new Project_Request(
                        rs.getInt("request_id"),
                        rs.getString("project_name"),
                        rs.getString("project_description"),
                        rs.getInt("major_id"),
                        rs.getInt("account_id"),
                        rs.getInt("status"),
                        rs.getDate("submit_time"),
                        rs.getInt("semester_id")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public List<ListProjectRequest> getProjectByID() {
        List<ListProjectRequest> list = new ArrayList<>();
        try {
            String sql = """
                     SELECT pr.request_id,
                            pr.project_name,
                            pr.status,
                            pr.reject_reason,
                            pr.submit_time,
                            s.student_code,
                            s.full_name
                     FROM Project_Request pr
                     JOIN Student s ON pr.account_id = s.account_id
                     ORDER BY pr.submit_time DESC
                     """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                ListProjectRequest prj = new ListProjectRequest(
                        rs.getInt("request_id"),
                        rs.getString("project_name"),
                        rs.getString("student_code"),
                        rs.getString("full_name"),
                        rs.getInt("status"),
                        rs.getString("reject_reason"),
                        rs.getDate("submit_time")
                );
                list.add(prj);
            }
        } catch (Exception e) {
            System.err.println("getProjectByID ERROR: " + e.getMessage());
        }
        return list;
    }

    public ProjectRequestDetail getProjectDetail(int id) {
        try {
            String sql = """
              SELECT p.request_id, p.project_name, p.project_description, p.major_id,
                            pr.prm_id, pr.student_code, pr.full_name,p.reject_reason,p.status,p.semester_id
                            FROM Project_Request p
                            JOIN Project_Request_Member pr ON p.request_id = pr.request_id
                            WHERE p.request_id = ?
        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            rs = st.executeQuery();

            ProjectRequestDetail detail = null;
            List<Project_Member_Request> members = new ArrayList<>();

            while (rs.next()) {
                if (detail == null) {
                    detail = new ProjectRequestDetail(
                            rs.getInt("request_id"),
                            rs.getString("project_name"),
                            rs.getString("project_description"),
                            rs.getInt("major_id"),
                            rs.getString("reject_reason"),
                            rs.getInt("status"),
                            rs.getInt("semester_id")
                    );
                }
                members.add(new Project_Member_Request(
                        rs.getInt("prm_id"),
                        id,
                        rs.getString("student_code"),
                        rs.getString("full_name")
                ));
            }

            if (detail != null) {
                detail.setMembers(members);
            }
            return detail;

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

  public void updateProject(Project_Request p) {
    try {
        String sql = """
            UPDATE Project_Request
            SET project_name        = ?,
                project_description = ?,
                major_id            = ?          
            WHERE request_id = ?
        """;
        st = connection.prepareStatement(sql);
        st.setObject(1, p.getProject_name());
        st.setObject(2, p.getProject_description());
        st.setObject(3, p.getMajor_id());
        st.setObject(4, p.getRequest_id());
        st.executeUpdate();
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}

    public void updateStatusProject(int request_id) {

        try {
            String sql = """
                         UPDATE Project_Request
                         SET status = 1        
                         WHERE request_id = ?
                         """;
            st = connection.prepareStatement(sql);

            st.setObject(1, request_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void updateStatusProject2(int request_id, String reject) {

        try {
            String sql = """
                         UPDATE Project_Request
                         SET status = 2,
                         reject_reason = ?
                         WHERE request_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, reject);
            st.setObject(2, request_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void deleteProjectRequet(int request_id) {
        try {
            String sql = """
                         DELETE FROM [dbo].[Project_Request]
                               WHERE request_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, request_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public List<ListProjectRequest> searchProject(String keyword) {

        List<ListProjectRequest> list = new ArrayList<>();

        try {

            String sql = """
            SELECT pr.request_id, pr.project_name, pr.status,
                             s.student_code,
                            s.full_name,pr.submit_time
                             FROM Project_Request pr
                            JOIN Student s ON pr.account_id = s.account_id
                             WHERE s.full_name LIKE ?
                            OR pr.project_name like ?
        """;

            PreparedStatement st = connection.prepareStatement(sql);

            st.setString(1, "%" + keyword + "%");
            st.setString(2, "%" + keyword + "%");

            ResultSet rs = st.executeQuery();

            while (rs.next()) {

                ListProjectRequest p = new ListProjectRequest();

                p.setRequest_id(rs.getInt("request_id"));
                p.setProject_name(rs.getString("project_name"));
                p.setStatus(rs.getInt("status"));

                p.setLeader_code(rs.getString("student_code"));
                p.setLeader_name(rs.getString("full_name"));
                p.setTime(rs.getDate("submit_time"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
