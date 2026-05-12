/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.AccountDAO;
import dal.RoleDAO;
import dal.StudentDAO;
import dal.TeacherDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.AccountWithRole;
import models.Accounts;
import models.Role;
import models.Students;
import models.Teachers;
import validation.Validate;

/**
 *
 * @author ADMIN
 */
public class UpdateInforByAdmin extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UpdateforAdmin</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UpdateforAdmin at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        AccountDAO accdao = new AccountDAO();
        StudentDAO studao = new StudentDAO();
        TeacherDAO teadao = new TeacherDAO();
        RoleDAO rodao = new RoleDAO();

        Accounts acc = accdao.getAccountByAccountID(id);
        List<Role> list = rodao.getlistRole();
        request.setAttribute("accupdate", acc);
        request.setAttribute("listrole", list);

        if (acc.getRoleId() == 1) {
            Students stu = studao.getStudentById(id);
            request.setAttribute("stuupdate", stu);
        } else if (acc.getRoleId() == 2) {
            Teachers tea = teadao.getTeacherByAccountId(id);
            request.setAttribute("teaupdate", tea);
        }
        request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("account_id"));
        int role = Integer.parseInt(request.getParameter("role_id"));
        String password = request.getParameter("newPassword").trim();
        String fullname = request.getParameter("full_name").trim();
        String phone = request.getParameter("phone").trim();
        String email = request.getParameter("email").trim();
        String code = request.getParameter("code").trim();
        String description = request.getParameter("description");
        String maxStr = request.getParameter("max_projects");
        int max_project = 0;
        if (maxStr != null && !maxStr.isEmpty()) {
            max_project = Integer.parseInt(maxStr);
        }
        if (request.getParameter("description") != null) {
            description = request.getParameter("description").trim();
        } else {
            description = "";
        }

        StudentDAO studentDAO = new StudentDAO();
        AccountDAO accDAO = new AccountDAO();
        TeacherDAO tedao = new TeacherDAO();
        RoleDAO rodao = new RoleDAO();
        Validate va  = new Validate();

        Accounts acc = accDAO.getAccountByAccountID(id);
        List<Role> list = rodao.getlistRole();
        request.setAttribute("accupdate", acc);
        request.setAttribute("listrole", list);
        if (role == 1) {
            request.setAttribute("stuupdate", studentDAO.getStudentById(id));
        } else if (role == 2) {
            request.setAttribute("teaupdate", tedao.getTeacherByAccountId(id));
        }

        if (!password.isEmpty() && !va.checkPass(password)) {
            request.setAttribute("error", "Mật khẩu 8-20 ký tự!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (!phone.isEmpty() && !va.checkPhone(phone)) {
            request.setAttribute("error", "Số điện thoại không đúng định dạng!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 1 && studentDAO.isStudentCodeExistExcept(code, id)) {
            request.setAttribute("error", "Mã sinh viên đã tồn tại!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 1 && studentDAO.isEmailExistExcept(email, id)) {
            request.setAttribute("error", "Email đã được sử dụng!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 1 && studentDAO.isPhoneExistExcept(phone, id)) {
            request.setAttribute("error", "Số điện thoại đã được sử dụng!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 2 && tedao.isTeacherCodeExistExcept(code, id)) {
            request.setAttribute("error", "Mã giáo viên đã tồn tại!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 2 && tedao.isEmailExistExcept(email, id)) {
            request.setAttribute("error", "Email đã được sử dụng!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }
        if (role == 2 && tedao.isPhoneExistExcept(phone, id)) {
            request.setAttribute("error", "Số điện thoại đã được sử dụng!");
            request.getRequestDispatcher("view/updateinforadmin.jsp").forward(request, response);
            return;
        }

        accDAO.updateAccountAdmin(new Accounts(id, password, role));
        if (role == 1) {
            studentDAO.updateStudentAdmin(new Students(code, fullname, phone, email, id));
        } else if (role == 2) {
            tedao.updateTeacherByAdmin(new Teachers(code, fullname, phone, email, description, id, max_project));
        }
        response.sendRedirect("update?id=" + id);

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
