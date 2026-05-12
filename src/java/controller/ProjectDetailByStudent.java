/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dal.MajorDAO;
import dal.MemberRequestDAO;
import dal.ProjectRequestDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import models.Accounts;
import models.Major;
import models.ProjectRequestDetail;
import models.Project_Member_Request;
import models.Project_Request;

/**
 *
 * @author admin
 */
public class ProjectDetailByStudent extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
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
            out.println("<title>Servlet ProjectDetailController</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProjectDetailController at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        MajorDAO major = new MajorDAO();
        List<Major> r = major.getMajor();
       
       int id = Integer.parseInt(request.getParameter("id"));
       ProjectRequestDAO prdao = new ProjectRequestDAO();
       ProjectRequestDetail pd = prdao.getProjectDetail(id);
        request.setAttribute("listMajor", r);
       request.setAttribute("p", pd);
       request.getRequestDispatcher("view/projectRequestDetail.jsp").forward(request, response);
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
  int id = Integer.parseInt(request.getParameter("id"));
    String project_name = request.getParameter("project_name");
    String project_description = request.getParameter("project_description");
    int major = Integer.parseInt(request.getParameter("major_id"));
    String[] memberIds = request.getParameterValues("member_id");
    String[] memberCodes = request.getParameterValues("member_code");
    String[] memberNames = request.getParameterValues("member_name");

    List<Project_Member_Request> list = new ArrayList<>();
    if (memberIds != null) {
        for (int i = 0; i < memberIds.length; i++) {
            Project_Member_Request m = new Project_Member_Request();
            m.setPrm_id(Integer.parseInt(memberIds[i]));
            m.setStudent_code(memberCodes[i]);
            m.setFull_name(memberNames[i]);
            list.add(m);
        }
    }

    ProjectRequestDAO dao = new ProjectRequestDAO();
    MemberRequestDAO mdao = new MemberRequestDAO();

    dao.updateProject(new Project_Request(id, project_name, project_description, major));
    mdao.updateMemberList(list);

    response.sendRedirect("projectdetail?id=" + id);
    }

    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
