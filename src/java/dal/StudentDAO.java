package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Students;

public class StudentDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public boolean register(String username, String password,
            String studentCode, String fullName,
            String phone, String email,
            int majorId, int campusId) {
        try {

            AccountDAO accDAO = new AccountDAO();
            int accountId = accDAO.insertAccount(username, password);

            if (accountId == -1) {
                return false;
            }

            String sql = "INSERT INTO Student (student_code, full_name, phone, email, account_id, major_id, campus_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            st = connection.prepareStatement(sql);
            st.setString(1, studentCode);
            st.setString(2, fullName);
            st.setString(3, phone);
            st.setString(4, email);
            st.setInt(5, accountId);
            st.setInt(6, majorId);
            st.setInt(7, campusId);
            st.executeUpdate();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Students getStudentById(int studentId) {
        try {
            String sql = """
                         SELECT * FROM Student s
                         join Account a on s.account_id = a.account_id 
                         where s.account_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setInt(1, studentId);
            rs = st.executeQuery();
            if (rs.next()) {
                return new Students(
                        rs.getInt("student_id"),
                        rs.getString("student_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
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

    public List<Students> getAllStudents() {
        List<Students> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Student";
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Students(
                        rs.getInt("student_id"),
                        rs.getString("student_code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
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

    public void updateStudent(Students stu) {
        try {
            String sql = "UPDATE Student SET full_name = ?, phone = ?, email = ? WHERE account_id = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, stu.getFullName());
            st.setString(2, stu.getPhone());
            st.setString(3, stu.getEmail());
            st.setInt(4, stu.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void updateStudentAdmin(Students stu) {
        try {
            String sql = """
                         UPDATE [dbo].[Student]
                            SET [student_code] = ?
                               ,[full_name] = ?
                               ,[phone] = ?
                               ,[email] = ?
                              
                          WHERE account_id = ?
                         """;
            st = connection.prepareStatement(sql);
            st.setString(1, stu.getStudentCode());
            st.setString(2, stu.getFullName());
            st.setString(3, stu.getPhone());
            st.setObject(4, stu.getEmail());
            st.setObject(5, stu.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void deleteStudent(int student) {
        try {
            String sql = """
                         DELETE FROM [dbo].[Student]
                               WHERE account_id =?
                         """;
            st = connection.prepareStatement(sql);
            st.setInt(1, student);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public boolean isStudentCodeExist(String studentCode) {
        try {
            String sql = "SELECT top 1 1 FROM Student WHERE student_code = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, studentCode);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public boolean isEmailExist(String email) {
        try {
            String sql = "SELECT top 1 1 FROM Student WHERE email = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, email);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isPhoneExist(String phone) {
        try {
            String sql = "SELECT top 1 1 FROM Student WHERE phone = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, phone);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isEmailExistExcept(String email, int accountId) {
        try {
            String sql = "SELECT top 1 1 FROM Student WHERE email = ? AND account_id != ?";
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
            String sql = "SELECT top 1 1 FROM Student WHERE phone = ? AND account_id != ?";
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

    public boolean isStudentCodeExistExcept(String studentCode, int accountId) {
        try {
            String sql = "SELECT top 1 1 FROM Student WHERE student_code = ? AND account_id != ?";
            st = connection.prepareStatement(sql);
            st.setString(1, studentCode);
            st.setInt(2, accountId);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public int countActiveRequest(int accountId) {
        try {
            String sql = """
                     SELECT COUNT(*) AS active_count
                     FROM Project_Request pr
                     WHERE pr.status IN (0, 1)
                       AND pr.account_id = ?
                     """;
            st = connection.prepareStatement(sql);
            st.setInt(1, accountId);
            rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt("active_count");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }
}
