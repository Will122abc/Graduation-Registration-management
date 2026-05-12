/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import jakarta.servlet.http.HttpSession;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Accounts;
import models.MemberFall;
import models.ProjectByTeacher;
import models.Teachers;
import models.TeacherwithAccount;
import models.TeacherwithMajor;

/**
 *
 * @author admin
 */
public class TeacherDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public boolean registerTeacher(String username, String password, Teachers s) {
        try {
            AccountDAO accDAO = new AccountDAO();
            int accountId = accDAO.insertAccount(username, password);
            if (accountId == -1) {
                return false;
            }

            String updateRole = """
                            UPDATE Account SET role_id = 2 WHERE account_id = ?
                            """;
            st = connection.prepareStatement(updateRole);
            st.setInt(1, accountId);
            st.executeUpdate();

            String sql = """
                     INSERT INTO Teacher (teacher_code, full_name, phone, email, description, max_projects,account_id, campus_id, major_id) 
                   VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)
                     """;
            st = connection.prepareStatement(sql);
            st.setString(1, s.getTeacherCode());
            st.setString(2, s.getFullName());
            st.setString(3, s.getPhone());
            st.setString(4, s.getEmail());
            st.setString(5, s.getDescription());
            st.setInt(6, s.getMax_project());
            st.setInt(7, accountId);
            st.setInt(8, s.getCampusId());
            st.setInt(9, s.getMajorId());
            st.executeUpdate();
            return true;
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return false;
        }
    }

    public void updateTeacher(Teachers s) {
        try {
            String sql = """
UPDATE Teacher SET teacher_code=?, full_name=?, phone=?, email=?, description=? 
                                         WHERE account_id=?
                     """;
            st = connection.prepareStatement(sql);
            st.setString(1, s.getTeacherCode());
            st.setString(2, s.getFullName());
            st.setString(3, s.getPhone());
            st.setString(4, s.getEmail());
            st.setString(5, s.getDescription());
            st.setInt(6, s.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
 public void updateTeacherByAdmin(Teachers s) {
        try {
            String sql = """
UPDATE Teacher SET teacher_code=?, full_name=?, phone=?, email=?, description=?,max_projects =?
                                         WHERE account_id=?
                     """;
            st = connection.prepareStatement(sql);
            st.setString(1, s.getTeacherCode());
            st.setString(2, s.getFullName());
            st.setString(3, s.getPhone());
            st.setString(4, s.getEmail());
            st.setString(5, s.getDescription());
            st.setInt(6, s.getMax_project());
            st.setInt(7, s.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    public Teachers getTeacherByAccountId(int accountId) {
        try {
            String sql = """
                         SELECT * FROM Teacher t
                         join account a on t.account_id = a.account_id
                         where t.account_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setInt(1, accountId);
            rs = st.executeQuery();
            if (rs.next()) {
                return new Teachers(
                        rs.getInt("teacher_id"),
                        rs.getString("teacher_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("description"),
                        rs.getInt("max_projects"),
                        rs.getInt("account_id"),
                        rs.getInt("major_id"),
                        rs.getInt("campus_id"),
                        rs.getString("password")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public TeacherwithAccount getTeacherByAccountId2(int accountId) {
        try {
            String sql = """
                         SELECT t.teacher_code,t.full_name,t.description,t.phone,t.email,a.username,a.password FROM Teacher t 
                                                  join Account a on t.account_id = a.account_id
                                                  WHERE t.account_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setInt(1, accountId);
            rs = st.executeQuery();
            if (rs.next()) {
                return new TeacherwithAccount(
                        rs.getString("teacher_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("description"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public List<Teachers> getAllTeachers() {
        List<Teachers> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Teacher ";
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Teachers s = new Teachers(
                        rs.getInt("teacher_id"),
                        rs.getString("teacher_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("description"),
                        rs.getInt("max_projects"),
                        rs.getInt("account_id"),
                        rs.getInt("major_id"),
                        rs.getInt("campus_id")
                );
                list.add(s);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<TeacherwithMajor> getAllTeachersForMajor() {
        List<TeacherwithMajor> list = new ArrayList<>();
        try {
            String sql = """
                            select t.teacher_id,t.full_name,m.major_name,t.major_id from Teacher t 
                              join Major m on t.major_id = m.major_id
                                           
                            						 
                         """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                TeacherwithMajor s = new TeacherwithMajor(rs.getInt("teacher_id"),
                        rs.getString("full_name"),
                        rs.getString("major_name"),
                        rs.getInt("major_id"));
                list.add(s);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<Teachers> getAllTeachers(int majorId) {
        List<Teachers> list = new ArrayList<>();
        try {
            String sql = """
                      SELECT * FROM Teacher t
                       JOIN Major m ON t.major_id = m.major_id
                       WHERE  t.major_id = ?
                     """;
            st = connection.prepareStatement(sql);

            st.setInt(1, majorId);

            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Teachers(
                        rs.getInt("teacher_id"),
                        rs.getString("teacher_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("description"),
                        rs.getInt("account_id"),
                        rs.getInt("major_id"),
                        rs.getInt("campus_id")
                ));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public void deleteTeacher(int accountId) {
        try {
            String sql = "DELETE FROM Teacher WHERE account_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, accountId);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public List<ProjectByTeacher> getProject(int account_id) {
        List<ProjectByTeacher> list = new ArrayList<>();
        try {
            String sql = """
                      select p.project_id,s.student_code,s.full_name,p.project_name,p.score,p.register_time,p.status from Project p 
                                                                        join Student s on p.account_id = s.account_id
                                                                        join Teacher t on p.teacher_id = t.teacher_id
                                                                        where t.account_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, account_id);
            rs = st.executeQuery();
            while (rs.next()) {
                ProjectByTeacher t = new ProjectByTeacher(rs.getInt("project_id"),
                        rs.getString("student_code"),
                        rs.getString("full_name"),
                        rs.getString("project_name"),
                        rs.getFloat("score"),
                        rs.getDate("register_time"),
                        rs.getInt("status"));
                list.add(t);
            }

        } catch (Exception e) {
        }
        return list;

    }

    public ProjectByTeacher getViewProject(int project_id) {
        try {
            String sql = """
            SELECT p.project_id, p.project_name, m.major_name,
                   t.full_name AS teacher_name, p.project_description,
                   pm.student_code, pm.full_name AS student_name,
                   p.score
            FROM Project p
            JOIN Student s ON p.account_id = s.account_id
            JOIN Teacher t ON p.teacher_id = t.teacher_id
            JOIN Major m ON p.major_id = m.major_id
            JOIN Project_Member pm ON p.project_id = pm.project_id
            WHERE p.project_id = ?
        """;
            st = connection.prepareStatement(sql);
            st.setInt(1, project_id);
            rs = st.executeQuery();

            ProjectByTeacher result = null;
            while (rs.next()) {
                if (result == null) {
                    result = new ProjectByTeacher();
                    result.setProject_id(rs.getInt("project_id"));
                    result.setProject_name(rs.getString("project_name"));
                    result.setMajor_name(rs.getString("major_name"));
                    result.setDescription(rs.getString("project_description"));
                    result.setScore(rs.getFloat("score"));
                    result.setMemeber(new ArrayList<>());
                }

                MemberFall mf = new MemberFall();
                mf.setStudent_code(rs.getString("student_code"));
                mf.setStudent_name(rs.getString("student_name"));
                result.getMemeber().add(mf);
            }
            return result;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateScoreByStudent(float score, int project_id) {
        try {
            String sql = """
                         
                         UPDATE [dbo].[Project]
                            SET
                               [score] = ?
                             
                          WHERE project_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setObject(1, score);
            st.setObject(2, project_id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public boolean isTeacherCodeExist(String code) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE teacher_code = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, code);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public boolean isEmailExist(String email) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE email = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, email);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public boolean isPhoneExist(String phone) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE phone = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, phone);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public boolean isCodeExist(String code) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE teacher_code = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, code);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public boolean isEmailExistExcept(String email, int accountId) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE email = ? AND account_id != ?";
            st = connection.prepareStatement(sql);
            st.setString(1, email);
            st.setInt(2, accountId);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isPhoneExistExcept(String phone, int accountId) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE phone = ? AND account_id != ?";
            st = connection.prepareStatement(sql);
            st.setString(1, phone);
            st.setInt(2, accountId);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isTeacherCodeExistExcept(String code, int accountId) {
        try {
            String sql = "SELECT top 1 1 FROM Teacher WHERE teacher_code = ? AND account_id != ?";
            st = connection.prepareStatement(sql);
            st.setString(1, code);
            st.setInt(2, accountId);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public int countCurrentProjects(int teacherId) {
        try {
            String sql = "SELECT COUNT(*) FROM Project WHERE teacher_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, teacherId);
            rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }

    public int getMaxProjects(int teacherId) {
        try {
            String sql = "SELECT max_projects FROM Teacher WHERE teacher_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, teacherId);
            rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt("max_projects");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return -1;
    }
}
