/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.MajorDAO;
import dal.MemberRequestDAO;
import dal.ProjectRequestDAO;
import dal.SemesterDAO;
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
import models.Major;
import models.Project_Member_Request;
import models.Project_Request;
import models.Role;
import models.Semester;

/**
 *
 * @author admin
 */
public class ProjectRequestByStudent extends HttpServlet {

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
        HttpSession session = request.getSession();
        Accounts accSession = (Accounts) session.getAttribute("account");
        if (accSession == null) {
            response.sendRedirect("login");
            return;
        }
        if (accSession.getRoleId() == 2) {
            response.sendRedirect("teacher");
            return;
        }
        if (accSession.getRoleId() == 3) {
            response.sendRedirect("admin");
            return;
        }

        MajorDAO majorDAO = new MajorDAO();
        SemesterDAO s = new SemesterDAO();
        List<Semester> lsits = s.getAllList();
        List<Major> listMajor = majorDAO.getMajor();
        request.setAttribute("listSemester", lsits);
        request.setAttribute("listMajor", listMajor);

        StudentDAO studentDAO = new StudentDAO();
        int activeCount = studentDAO.countActiveRequest(accSession.getAccountId());
        if (activeCount >= 1) {
            request.setAttribute("error", "Bạn đã đăng ký đề tài! Chỉ được đăng ký lại khi bị từ chối.");
        }

        request.getRequestDispatcher("view/projectRequest.jsp").forward(request, response);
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
        Accounts acc = (Accounts) session.getAttribute("account");
        int accountid = acc.getAccountId();
        StudentDAO studentDAO = new StudentDAO();
        int activeCount = studentDAO.countActiveRequest(accountid);

        if (activeCount >= 1) {
            request.setAttribute("error", "Bạn đã đăng ký đề tài!!!");
            MajorDAO major = new MajorDAO();
            request.setAttribute("listMajor", major.getMajor());
            SemesterDAO sd = new SemesterDAO();
            request.setAttribute("listSemester", sd.getAllList());
            request.getRequestDispatcher("view/projectRequest.jsp").forward(request, response);
            return;
        }

        String name = request.getParameter("project_name");
        String description = request.getParameter("project_description");
        int major = Integer.parseInt(request.getParameter("major_id"));
        int semester = Integer.parseInt(request.getParameter("semester_id"));
        SemesterDAO dao = new SemesterDAO();
        if (!dao.isSemesterActive(semester)) {
            request.setAttribute("error", "Kỳ đăng ký này đã hết hạn, vui lòng chọn kỳ khác!");
            MajorDAO major2 = new MajorDAO();
            request.setAttribute("listMajor", major2.getMajor());
            SemesterDAO sd = new SemesterDAO();
            request.setAttribute("listSemester", sd.getAllList());
            request.getRequestDispatcher("view/projectRequest.jsp").forward(request, response);
            return;

        }
        String[] memberCodes = {
            request.getParameter("member_code1"),
            request.getParameter("member_code2"),
            request.getParameter("member_code3"),
            request.getParameter("member_code4"),
            request.getParameter("member_code5")
        };
        String[] memberNames = {
            request.getParameter("member_name1"),
            request.getParameter("member_name2"),
            request.getParameter("member_name3"),
            request.getParameter("member_name4"),
            request.getParameter("member_name5")
        };

        MemberRequestDAO mrd = new MemberRequestDAO();
        mrd.insertMember(name, description, major, accountid, semester, memberCodes, memberNames);
        response.sendRedirect("project?id=" + accountid);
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
