package controller;

import dal.AccountDAO;
import dal.CampusDAO;
import dal.MajorDAO;
import dal.StudentDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;
import models.Campus;
import models.Major;
import validation.Validate;

public class RegisterController extends HttpServlet {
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
            out.println("<title>Servlet PrọectRequestController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PrọectRequestController at " + request.getContextPath() + "</h1>");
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
        CampusDAO campusDAO = new CampusDAO();
        MajorDAO majorDAO = new MajorDAO();
        request.setAttribute("listcampus", campusDAO.getCampus());
        request.setAttribute("majorlist", majorDAO.getMajor());
        request.getRequestDispatcher("view/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username").trim();
        String password = request.getParameter("password").trim();
        String studentCode = request.getParameter("studentID").trim();
        String fullName = request.getParameter("fullname").trim();
        String phone = request.getParameter("phone").trim();
        String email = request.getParameter("email").trim();
        int majorId = Integer.parseInt(request.getParameter("major"));
        int campusId = Integer.parseInt(request.getParameter("campus"));

        StudentDAO studentDAO = new StudentDAO();
        AccountDAO accDAO = new AccountDAO();
        Validate va  = new Validate();

        request.setAttribute("username", username);
        request.setAttribute("password", password);
        request.setAttribute("fullname", fullName);
        request.setAttribute("studentID", studentCode);
        request.setAttribute("phone", phone);
        request.setAttribute("email", email);
        request.setAttribute("major", majorId);
        request.setAttribute("campus", campusId);
        if (!va.checkUserName(username)) {
            request.setAttribute("error", "Tên tài khoản 6-12 ký tự!");
            doGet(request, response);
            return;
        }
        if (!va.checkPass(password)) {
            request.setAttribute("error", "Mật khẩu 8-20 ký tự!");
            doGet(request, response);
            return;
        }

        if (!va.checkPhone(phone)) {
            request.setAttribute("error", "Số điện thoại không đúng định dạng!");
            doGet(request, response);
            return;
        }
        if (accDAO.isUsernameExist(username)) {
            request.setAttribute("error", "Username đã tồn tại!");
            doGet(request, response);
            return;
        }
        if (studentDAO.isStudentCodeExist(studentCode)) {
            request.setAttribute("error", "Mã sinh viên đã tồn tại!");
            doGet(request, response);
            return;
        }

        if ( studentDAO.isEmailExist(email)) {
            request.setAttribute("error", "Email đã được sử dụng!");
            doGet(request, response);
            return;
        }
        if (studentDAO.isPhoneExist(phone)) {
            request.setAttribute("error", "Số điện thoại đã được sử dụng!");
            doGet(request, response);
            return;
        }

        boolean success = studentDAO.register(username, password, studentCode, fullName, phone, email, majorId, campusId);
        if (success) {
            response.sendRedirect("login?success=true");
        } else {
            request.setAttribute("error", "Đăng ký thất bại!");
            doGet(request, response);
        }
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
