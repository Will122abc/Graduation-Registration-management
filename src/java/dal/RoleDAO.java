/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Role;

/**
 *
 * @author ADMIN
 */
public class RoleDAO extends DBContext {

    PreparedStatement st;
    ResultSet rs;

    public List<Role> getlistRole() {
        List<Role> list = new ArrayList<>();
        String sql = "SELECT * FROM Role";
        try {
            st = connection.prepareStatement(sql); 
            rs = st.executeQuery();
            while (rs.next()) {
                int role = rs.getInt("role_id");
                String roleName = rs.getString("role_name");
                list.add(new Role(role, roleName));
            }
        } catch (Exception e) {
            System.err.println( e.getMessage());
        }
        return list; 
    }
}
