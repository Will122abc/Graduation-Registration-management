/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.AccountDAO;
import dal.StudentDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.Accounts;
import models.Students;
import validation.Validate;

/**
 *
 * @author admin
 */
public class InforStudentController extends HttpServlet {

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
            out.println("<title>Servlet InforController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet InforController at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        Accounts accSession = (Accounts) session.getAttribute("account");
       
        int id = accSession.getAccountId();
        AccountDAO accdao = new AccountDAO();
        StudentDAO studao = new StudentDAO();
        Accounts acc = accdao.getAccountByAccountID(id);
        Students stu = studao.getStudentById(id);
        request.setAttribute("inforacc", acc);
        request.setAttribute("inforstu", stu);
        request.getRequestDispatcher("view/infor.jsp").forward(request, response);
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
        HttpSession session = request.getSession();
        Accounts accSession = (Accounts) session.getAttribute("account");

        int username = accSession.getAccountId();

        String fullname = request.getParameter("full_name").trim();
        String phone = request.getParameter("phone").trim();
        String email = request.getParameter("email").trim();
        String passnew = request.getParameter("newPassword").trim();
        AccountDAO accdao = new AccountDAO();
        StudentDAO studao = new StudentDAO();
        Validate va  = new Validate();

        if (!va.checkPass(passnew)) {
            request.setAttribute("error", "Mật khẩu 8-20 ký tự!");
            doGet(request, response);
            return;
        }

        if (!va.checkPhone(phone)) {
            request.setAttribute("error", "Số điện thoại không đúng định dạng!");
            doGet(request, response);
            return;
        }

        if (studao.isEmailExistExcept(email,username)) {
            request.setAttribute("error", "Email đã được sử dụng!");
            doGet(request, response);
            return;
        }
        if (studao.isPhoneExistExcept(phone,username)) {
            request.setAttribute("error", "Số điện thoại đã được sử dụng!");
            doGet(request, response);
            return;
        }
        accdao.updatePassword(new Accounts(username, passnew));
        studao.updateStudent(new Students(fullname, phone, email, username));
        response.sendRedirect("infor?success=true");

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
