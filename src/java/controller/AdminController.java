/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dal.AccountDAO;
import dal.CampusDAO;
import dal.MajorDAO;
import dal.ProjectRequestDAO;
import dal.SemesterDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import models.AccountWithRole;
import models.Campus;
import models.ListProjectRequest;
import models.Major;
import models.Semester;

/**
 *
 * @author ADMIN
 */
public class AdminController extends HttpServlet {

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
            out.println("<title>Servlet AdminAccountController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AdminAccountController at " + request.getContextPath() + "</h1>");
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

        String tab = request.getParameter("tab");
        if (tab == null) {
            tab = "projects";
        }
        request.setAttribute("tab", tab);

        if (tab.equals("projects")) {

            String keyword = request.getParameter("keyword");
            ProjectRequestDAO pr = new ProjectRequestDAO();
            List<ListProjectRequest> listProject;

            if (keyword != null && !keyword.trim().isEmpty()) {
                listProject = pr.searchProject(keyword);
            } else {
                listProject = pr.getProjectByID();
            }

            int page = 1;
            int pageSize = 5;

            String pageStr = request.getParameter("pageProject");
            if (pageStr != null) {
                page = Integer.parseInt(pageStr);
            }

            int total = listProject.size();
            int totalPage = (int) Math.ceil((double) total / pageSize);

            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, total);

            List<ListProjectRequest> listPage = listProject.subList(start, end);

            request.setAttribute("listProject", listPage);
            request.setAttribute("currentPageProject", page);
            request.setAttribute("totalPageProject", totalPage);
            request.setAttribute("keyword", keyword);

        } else if (tab.equals("accounts")) {

            String keyword_account = request.getParameter("keyword_account");
            AccountDAO dao = new AccountDAO();
            List<AccountWithRole> list;

            if (keyword_account != null && !keyword_account.trim().isEmpty()) {
                list = dao.searchAccount(keyword_account);
            } else {
                list = dao.getAccountWithRole();
            }

            int page = 1;
            int pageSize = 5;

            String pageStr = request.getParameter("page");
            if (pageStr != null) {
                page = Integer.parseInt(pageStr);
            }

            int total = list.size();
            int totalPage = (int) Math.ceil((double) total / pageSize);

            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, total);

            List<AccountWithRole> listPage = list.subList(start, end);

            request.setAttribute("listA", listPage);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPage", totalPage);
            request.setAttribute("keyword_account", keyword_account);

        } else if (tab.equals("semester")) {

            SemesterDAO semes = new SemesterDAO();
            List<Semester> list = semes.getAllList();

            int page = 1;
            int pageSize = 5;

            String pageStr = request.getParameter("pageSemester");
            if (pageStr != null) {
                page = Integer.parseInt(pageStr);
            }

            int total = list.size();
            int totalPage = (int) Math.ceil((double) total / pageSize);

            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, total);

            List<Semester> listPage = list.subList(start, end);

            request.setAttribute("listSemester", listPage);
            request.setAttribute("currentPageSemester", page);
            request.setAttribute("totalPageSemester", totalPage);
        }else if(tab.equals("campus_major")){
           MajorDAO majordao = new MajorDAO();
           CampusDAO campusdao = new CampusDAO();
           List<Major>listma = majordao.getMajor();
           List<Campus>listcam= campusdao.getCampus();
           request.setAttribute("listCampus", listcam);
           request.setAttribute("listMajor", listma);
        
        }

        request.getRequestDispatcher("view/admin.jsp").forward(request, response);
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
