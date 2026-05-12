/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.AccountDAO;
import dal.CampusDAO;
import dal.MajorDAO;
import dal.StudentDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import models.Accounts;
import models.Campus;
import models.Major;
import validation.Validate;

/**
 *
 * @author admin
 */
public class AdminCreateStudent extends HttpServlet {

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
            out.println("<title>Servlet AdminCreateController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AdminCreateController at " + request.getContextPath() + "</h1>");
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
      
        CampusDAO camdao = new CampusDAO();
        MajorDAO madao = new MajorDAO();
        List<Major> list2 = madao.getMajor();
        List<Campus> list = camdao.getCampus();
        request.setAttribute("listMajor", list2);
        request.setAttribute("listCampus", list);
        request.getRequestDispatcher("view/accAdminStudent.jsp").forward(request, response);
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
       String username = request.getParameter("username").trim();
    String password = request.getParameter("password").trim();
    String full_name = request.getParameter("full_name").trim();
    String phone = request.getParameter("phone").trim();
    String email = request.getParameter("email").trim();
    String code = request.getParameter("code").trim();
    int major_id = Integer.parseInt(request.getParameter("major_id"));
    int campus_id = Integer.parseInt(request.getParameter("campus_id"));

    StudentDAO studao = new StudentDAO();
    AccountDAO dao = new AccountDAO();
    Validate va = new Validate();

    request.setAttribute("major", major_id);
    request.setAttribute("campus", campus_id);

    String errorMsg = null;

    if (!va.checkUserName(username)) {
        errorMsg = "Tên tài khoản 6-12 ký tự!";
    } else if (!va.checkPass(password)) {
        errorMsg = "Mật khẩu 8-20 ký tự!";
    } else if (!va.checkPhone(phone)) {
        errorMsg = "Số điện thoại không đúng định dạng!";
    } else if (studao.isStudentCodeExist(code)) {
        errorMsg = "Mã sinh viên đã tồn tại!";
    } else if (dao.isUsernameExist(username)) {
        errorMsg = "Username đã tồn tại!";
    } else if (studao.isEmailExist(email)) {
        errorMsg = "Email đã được sử dụng!";
    } else if (studao.isPhoneExist(phone)) {
        errorMsg = "Số điện thoại đã được sử dụng!";
    }

    if (errorMsg != null) {   
        request.setAttribute("error", errorMsg);

        CampusDAO camdao = new CampusDAO();
        MajorDAO madao = new MajorDAO();
        request.setAttribute("listMajor", madao.getMajor());
        request.setAttribute("listCampus", camdao.getCampus());

        request.getRequestDispatcher("view/accAdminStudent.jsp").forward(request, response);
        return;
    }

    studao.register(username, password, code, full_name, phone, email, major_id, campus_id);
    response.sendRedirect("admin?tab=accounts");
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
