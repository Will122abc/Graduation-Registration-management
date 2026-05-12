/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import com.oracle.wls.shaded.org.apache.regexp.recompile;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.ListProject;
import models.MemberFall;
import models.ProjectFallDetail;
import models.ViewStudentProject;

/**
 *
 * @author admin
 */
public class ProjectFallDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public int insertProject(String project_name, String description, int major_id, int account_id, int teacher_id, int request_id, int semester_id) {
        try {
            String sql = """
            INSERT INTO [dbo].[Project]
                       ([project_name]
                       ,[project_description]
                       ,[major_id]
                       ,[account_id]
                       ,[teacher_id]
                       ,[request_id]
                       ,[semester_id]
                       ,[status])
             VALUES (?,?,?,?,?,?,?,1)
        """;
            st = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            st.setString(1, project_name);
            st.setString(2, description);
            st.setInt(3, major_id);
            st.setInt(4, account_id);
            st.setInt(5, teacher_id);
            st.setInt(6, request_id);
            st.setInt(7, semester_id);
            st.executeUpdate();
            rs = st.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    public List<ListProject> getListProjectFall() {
        List<ListProject> list = new ArrayList<>();
        try {
            String sql = """
                                   select p.project_id, p.account_id, s.student_code, 
                                     s.full_name as student_name, p.project_name, 
                                    t.full_name as teacher_name ,p.status
                                    from Project p 
                                    join Student s on p.account_id = s.account_id
                                    join Teacher t on p.teacher_id = t.teacher_id
                         """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();

            while (rs.next()) {
                ListProject pr = new ListProject(
                        rs.getInt("project_id"),
                        rs.getInt("account_id"),
                        rs.getString("student_code"),
                        rs.getString("student_name"),
                        rs.getString("project_name"),
                        rs.getString("teacher_name"),
                        rs.getInt("status")
                );
                list.add(pr);
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<ListProject> getListProjectFall(int account_id) {
        List<ListProject> list = new ArrayList<>();
        try {
            String sql = """
               SELECT p.project_id,
                    p.account_id,
                    s.student_code,
                    s.full_name AS student_name,
                    p.project_name,
                    t.full_name AS teacher_name,
                    p.status
             FROM Project p
             JOIN Teacher t ON p.teacher_id = t.teacher_id
             JOIN Student s ON s.account_id = p.account_id
             WHERE p.account_id = ?
                     """;
            st = connection.prepareStatement(sql);
            st.setObject(1, account_id);
            rs = st.executeQuery();

            while (rs.next()) {
                ListProject pr = new ListProject(
                        rs.getInt("project_id"),
                        rs.getInt("account_id"),
                        rs.getString("student_code"),
                        rs.getString("student_name"),
                        rs.getString("project_name"),
                        rs.getString("teacher_name"),
                        rs.getInt("status")
                );
                list.add(pr);
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public ProjectFallDetail getProjectwithTeacher(int project_id) {
        try {

            String sql = """
         SELECT p.project_id,p.project_name, p.project_description, 
           t.full_name as teacher_name,t.teacher_id, t.major_id,m.major_name, p.score 
           FROM Project p
          JOIN Teacher t ON p.teacher_id = t.teacher_id
          JOIN Major m ON p.major_id = m.major_id
          WHERE p.project_id = ?
                                     
                                     
        """;
            st = connection.prepareStatement(sql);
            st.setInt(1, project_id);
            rs = st.executeQuery();

            if (rs.next()) {
                ProjectFallDetail detail = new ProjectFallDetail();
                detail.setProject_id(rs.getInt("project_id"));
                detail.setProject_name(rs.getString("project_name"));
                detail.setDescription(rs.getString("project_description"));
                detail.setTeacher_name(rs.getString("teacher_name"));
                detail.setMajor_id(rs.getInt("major_id"));
                detail.setTeacher_id(rs.getInt("teacher_id"));
                detail.setMajor(rs.getString("major_name"));
                detail.setScore(rs.getFloat("score"));

                String sqlMember = """
                                   SELECT * FROM Project_Member WHERE project_id = ?
                                   """;
                st = connection.prepareStatement(sqlMember);
                st.setInt(1, project_id);
                rs  = st.executeQuery();

                List<MemberFall> members = new ArrayList<>();
                while (rs.next()) {
                    MemberFall mf = new MemberFall();
                    mf.setStudent_code(rs.getString("student_code"));
                    mf.setStudent_name(rs.getString("full_name"));
                    members.add(mf);
                }
                detail.setMember(members);
                return detail;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public ViewStudentProject getProjectwithStudent(int project_id) {

        try {

            String sql = """
            select p.project_name , m.major_name,s.semester_name,p.project_description, pm.student_code
            ,pm.full_name,p.status,p.score,t.teacher_code,t.full_name as teacher_name , t.phone,t.email
            ,t.description as teacher_description
             from Project p 
            join Project_Member pm on p.project_id = pm.project_id
            join Teacher t on p.teacher_id = t.teacher_id
            join Major m on p.major_id = m.major_id
            join Registration_Semester s on p.semester_id = s.semester_id
            where p.project_id = ?
            """;

            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, project_id);
            ResultSet rs = st.executeQuery();

            ViewStudentProject detail = null;
            List<MemberFall> members = new ArrayList<>();

            while (rs.next()) {

                if (detail == null) {

                    detail = new ViewStudentProject();
                    detail.setProject_name(rs.getString("project_name"));
                    detail.setMajor_project(rs.getString("major_name"));
                    detail.setDescription_project(rs.getString("project_description"));
                    detail.setSemester(rs.getString("semester_name"));
                    detail.setScore(rs.getFloat("score"));
                    detail.setStatus(rs.getInt("status"));
                    detail.setTeacher_code(rs.getString("teacher_code"));
                    detail.setTeacher_name(rs.getString("teacher_name"));
                    detail.setPhone(rs.getString("phone"));
                    detail.setEmail(rs.getString("email"));
                    detail.setDescription_teacher(rs.getString("teacher_description"));
                }

                MemberFall mf = new MemberFall();
                mf.setStudent_code(rs.getString("student_code"));
                mf.setStudent_name(rs.getString("full_name"));

                members.add(mf);
            }

            if (detail != null) {
                detail.setMember(members);
                
            }

            return detail;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void updatePtojectwithTeacher(ProjectFallDetail p) {
        try {
            String sql = """
                         UPDATE [dbo].[Project]
                            SET
                               [teacher_id] = ?
                               
                               ,[score] = ?
                              
                          WHERE  project_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, p.getTeacher_id());
            st.setObject(2, p.getScore());
            st.setObject(3, p.getProject_id());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public void deleteProjectFall(int project_id) {
        try {
            String sql = """
                         DELETE FROM [dbo].[Project]
                               WHERE project_id = ?
                         
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, project_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public List<ListProject> searchProject(String keyword) {
        List<ListProject> list = new ArrayList<>();
        try {
            String sql = """
                    select p.project_id, p.account_id, s.student_code, 
                    s.full_name as student_name, p.project_name, 
                    t.full_name as teacher_name ,p.status
                     from Project p 
                     join Student s on p.account_id = s.account_id
                     join Teacher t on p.teacher_id = t.teacher_id
                     where s.full_name like ?
                     """;
            st = connection.prepareStatement(sql);
            st.setObject(1, "%" + keyword + "%");
            rs = st.executeQuery();
            while (rs.next()) {
                ListProject p = new ListProject(
                        rs.getInt("project_id"),
                        rs.getInt("account_id"),
                        rs.getString("student_code"),
                        rs.getString("student_name"),
                        rs.getString("project_name"),
                        rs.getString("teacher_name"),
                        rs.getInt("status")
                );
                list.add(p);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public void updateStatusProgress(int id) {
        try {
            String sql = """
                        UPDATE [dbo].[Project]
                           SET [status] = 1
                              
                         WHERE [request_id] =?
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

    public static void main(String[] args) {
        ProjectFallDAO dao = new ProjectFallDAO();
        ViewStudentProject s = dao.getProjectwithStudent(8);
        System.out.println(s);
    }
    public void updateStatusProgress2(int id) {
        try {
            String sql = """
                        UPDATE [dbo].[Project]
                           SET 
                              [status] = 2
                              
                         WHERE project_id =?
                        """;
            st = connection.prepareStatement(sql);
            st.setObject(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

    }

  
}
