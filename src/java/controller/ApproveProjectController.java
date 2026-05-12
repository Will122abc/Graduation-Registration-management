/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.MajorDAO;
import dal.MemberFallDAO;
import dal.MemberRequestDAO;
import dal.ProjectFallDAO;
import dal.ProjectRequestDAO;
import dal.TeacherDAO;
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
import models.Teachers;

/**
 *
 * @author admin
 */
public class ApproveProjectController extends HttpServlet {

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
            out.println("<title>Servlet ApproveProjectController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ApproveProjectController at " + request.getContextPath() + "</h1>");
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
       
        String id = request.getParameter("id");
        String key = request.getParameter("keyword");
        String major_key = request.getParameter("majorId");
        TeacherDAO tedao = new TeacherDAO();
        MajorDAO majorDAO = new MajorDAO();
        ProjectRequestDAO prdao = new ProjectRequestDAO();
        Project_Request r = prdao.getProjectByid(Integer.parseInt(id));
        request.setAttribute("sid", r.getAccount_id());
        List<Teachers> listteacher;
        if (major_key != null) {

            listteacher = tedao.getAllTeachers(Integer.parseInt(major_key));

        } else {
            listteacher = tedao.getAllTeachers();

        }
        if (id != null) {
            request.setAttribute("request_id", Integer.parseInt(id));
        }
        List<Major> list1 = majorDAO.getMajor();

        request.setAttribute("listTeachers", listteacher);
        request.setAttribute("majorlist", list1);

        request.getRequestDispatcher("view/approveProject.jsp").forward(request, response);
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

        MemberFallDAO memdao = new MemberFallDAO();
        ProjectRequestDAO prdao = new ProjectRequestDAO();
        MemberRequestDAO memrdao = new MemberRequestDAO();
        TeacherDAO tedao = new TeacherDAO();
        MajorDAO majorDAO = new MajorDAO();
        ProjectFallDAO pro = new ProjectFallDAO();
        int account_id = Integer.parseInt(request.getParameter("sid"));
        int request_id = Integer.parseInt(request.getParameter("id"));
        int teacher_id = Integer.parseInt(request.getParameter("teacherId"));
        int maxProjects = tedao.getMaxProjects(teacher_id);
        int currentProjects = tedao.countCurrentProjects(teacher_id);
        if (currentProjects >= maxProjects) {
            List<Teachers> listteacher = tedao.getAllTeachers(); 
            request.setAttribute("error", "Giáo viên này đã đạt tối đa " + maxProjects + " đề tài! Vui lòng chọn giáo viên khác.");
            request.setAttribute("request_id", request_id); 
            request.setAttribute("listTeachers", listteacher);
            request.setAttribute("majorlist", majorDAO.getMajor());
            request.getRequestDispatcher("view/approveProject.jsp").forward(request, response);
            return;
        }
        Project_Request a = prdao.getProjectByid(request_id);
        List<Project_Member_Request> prmember = memrdao.getMembersByRequestId(request_id);
        memdao.insertMember(a.getProject_name(), a.getProject_description(), a.getMajor_id(), account_id, teacher_id, request_id, a.getSemester_id(), prmember);
        prdao.updateStatusProject(request_id);
        response.sendRedirect("admin");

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
