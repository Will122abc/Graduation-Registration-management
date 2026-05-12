/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dal.ProjectFallDAO;
import dal.RoleDAO;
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
import models.ProjectFallDetail;
import models.Role;
import models.Teachers;
import models.TeacherwithMajor;

/**
 *
 * @author admin
 */
public class ViewProjectManager extends HttpServlet {
   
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
            out.println("<title>Servlet ViewProjectWithTeacher</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ViewProjectWithTeacher at " + request.getContextPath () + "</h1>");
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
      
        int id = Integer.parseInt(request.getParameter("id"));
        TeacherDAO tdao = new TeacherDAO();
        List<TeacherwithMajor>list =tdao.getAllTeachersForMajor();
        ProjectFallDAO pdao = new ProjectFallDAO();
        ProjectFallDetail d = pdao.getProjectwithTeacher(id);        
        request.setAttribute("listTeacher", list);
        request.setAttribute("project", d);      
      request.getRequestDispatcher("view/ViewManagerProject.jsp").forward(request, response);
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
        int project_id = Integer.parseInt(request.getParameter("projectId"));
        int teacher_id = Integer.parseInt(request.getParameter("teacher_id"));
        float core = Float.parseFloat(request.getParameter("score"));
        ProjectFallDAO dao = new ProjectFallDAO();
        dao.updatePtojectwithTeacher(new ProjectFallDetail(project_id, teacher_id, core));
        if(core>0){
        dao.updateStatusProgress2(project_id);
        }
        
        response.sendRedirect("viewManageProject?id="+project_id);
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
