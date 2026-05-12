package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.AccountFull;
import models.AccountWithRole;
import models.Accounts;

public class AccountDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public int insertAccount(String username, String password) {
        try {
            String sql = "INSERT INTO Account (username, password) VALUES (?, ?)";
            st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            st.setString(1, username);
            st.setString(2, password);
            st.executeUpdate();

            rs = st.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return -1;
    }

    public int insertAccountTeacher(String username, String password) {
        try {
            String sql = "INSERT INTO Account (username, password, role_id) VALUES (?, ?, 2)";
            st = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            st.setString(1, username);
            st.setString(2, password);
            st.executeUpdate();

            rs = st.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return -1;
    }

    public Accounts getAccountByUsername(String username) {
        try {
            String sql = "SELECT * FROM Account WHERE username = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, username);
            rs = st.executeQuery();
            if (rs.next()) {
                return new Accounts(
                        rs.getInt("account_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("role_id")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public Accounts getAccountByAccountID(int username) {
        try {
            String sql = "SELECT * FROM Account WHERE account_id = ?";
            st = connection.prepareStatement(sql);
            st.setInt(1, username);
            rs = st.executeQuery();
            if (rs.next()) {
                return new Accounts(
                        rs.getInt("account_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("role_id")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public List<Accounts> getAccount() {
        List<Accounts> list = new ArrayList<>();
        try {
            String sql = """
                     SELECT a.account_id, a.username, a.password, a.role_id, r.role_name
                     FROM Account a
                     JOIN Role r ON a.role_id = r.role_id
                     """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Accounts(
                        rs.getInt("account_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("role_id"),
                        rs.getString("role_name")
                ));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<AccountWithRole> getAccountWithRole() {
        List<AccountWithRole> list = new ArrayList<>();
        try {
            String sql = """
                                 SELECT a.account_id, a.username, a.password, r.role_name, p.request_id
                                  FROM Account a
                                  JOIN Role r ON a.role_id = r.role_id
                                  LEFT JOIN Project_Request p ON a.account_id = p.account_id
                         """;
            st = connection.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new AccountWithRole(
                        rs.getInt("request_id"),
                        rs.getInt("account_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role_name")
                ));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public void updatePassword(Accounts acc) {
        try {
            String sql = "UPDATE Account SET password = ? WHERE account_id = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, acc.getPassword());
            st.setInt(2, acc.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public boolean isUsernameExist(String username) {
        try {
            String sql = "SELECT Top 1 1 FROM Account WHERE username = ?";
            st = connection.prepareStatement(sql);
            st.setString(1, username);
            rs = st.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return false;
    }

    public void deleteAccount(int id) {

        try {
            String sql = """
                         DELETE FROM [dbo].[Account]
                               WHERE account_id=?
                         """;
            st = connection.prepareStatement(sql);
            st.setInt(1, id);
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println("Lỗi xóa: " + e.getMessage());
        }
    }

    public void updateAccountAdmin(Accounts acc) {
        try {
            String sql = """
                        UPDATE [dbo].[Account]
                            SET
                               [password] = ?
                               ,[role_id] = ?
                          WHERE account_id= ?
                         """;
            st = connection.prepareStatement(sql);
            st.setString(1, acc.getPassword());
            st.setInt(2, acc.getRoleId());
            st.setInt(3, acc.getAccountId());
            st.executeUpdate();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public AccountFull getAccountFull(int id) {
        try {
            String sql = """
                     SELECT a.username, a.password, r.role_name,
                                                 COALESCE(s.student_code, t.teacher_code) AS code,
                                                 COALESCE(s.full_name,    t.full_name)    AS full_name,
                                                 COALESCE(s.phone,        t.phone)        AS phone,
                                                 COALESCE(s.email,        t.email)        AS email,
                                                 COALESCE(ms.major_name,  mt.major_name)  AS major_name,
                                                 COALESCE(cs.campus_name, ct.campus_name) AS campus_name,
                                                 t.description,t.max_projects
                                          FROM Account a
                                          JOIN Role r        ON a.role_id    = r.role_id
                                          LEFT JOIN Student s  ON a.account_id = s.account_id
                                          LEFT JOIN Major ms   ON s.major_id   = ms.major_id
                                          LEFT JOIN Campus cs  ON s.campus_id  = cs.campus_id
                                          LEFT JOIN Teacher t  ON a.account_id = t.account_id
                                          LEFT JOIN Major mt   ON t.major_id   = mt.major_id
                                          LEFT JOIN Campus ct  ON t.campus_id  = ct.campus_id
                                          WHERE a.account_id = ?
                     """;
            st = connection.prepareStatement(sql);
            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()) {
                return new AccountFull(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role_name"),
                        rs.getString("code"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("major_name"),
                        rs.getString("campus_name"),
                        rs.getString("description"),
                        rs.getInt("max_projects")
                );
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public List<AccountWithRole> searchAccount(String key) {
        List<AccountWithRole> list = new ArrayList<>();
        try {
            String sql = """
                     select a.account_id, a.username, a.password, r.role_name from Account a
                     join Role r on a.role_id = r.role_id
                     where username like ?
                     """;
            st = connection.prepareStatement(sql);
            st.setObject(1, "%" + key + "%");
            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new AccountWithRole(
                        rs.getInt("account_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role_name")
                ));
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

   
}
