package shtms.controller;

import shtms.dao.DepartmentDAO;
import shtms.model.Department;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class DepartmentServlet extends HttpServlet {
    
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                // Get all departments from DAO
                request.setAttribute("departments", departmentDAO.getAllDepartments());
                request.getRequestDispatcher("/WEB-INF/views/departmentList.jsp").forward(request, response);
            } else if (action.equals("/new")) {
                request.getRequestDispatcher("/WEB-INF/views/departmentForm.jsp").forward(request, response);
            } else if (action.equals("/edit")) {
                int id = Integer.parseInt(request.getParameter("id"));
                Department dept = departmentDAO.getDepartmentById(id);
                request.setAttribute("department", dept);
                request.getRequestDispatcher("/WEB-INF/views/departmentForm.jsp").forward(request, response);
            } else if (action.equals("/delete")) {
                int id = Integer.parseInt(request.getParameter("id"));
                departmentDAO.deleteDepartment(id);
                response.sendRedirect(request.getContextPath() + "/department/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action.equals("/insert")) {
                Department d = new Department();
                d.setDeptName(request.getParameter("deptName"));
                d.setLocation(request.getParameter("location"));
                departmentDAO.insertDepartment(d);
                response.sendRedirect(request.getContextPath() + "/department/");
            } else if (action.equals("/update")) {
                Department d = new Department();
                d.setDeptId(Integer.parseInt(request.getParameter("deptId")));
                d.setDeptName(request.getParameter("deptName"));
                d.setLocation(request.getParameter("location"));
                departmentDAO.updateDepartment(d);
                response.sendRedirect(request.getContextPath() + "/department/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}