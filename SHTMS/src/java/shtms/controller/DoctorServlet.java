package shtms.controller;

import shtms.dao.DoctorDAO;
import shtms.dao.DepartmentDAO;
import shtms.model.Doctor;
import shtms.model.Department;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class DoctorServlet extends HttpServlet {
    
    private DoctorDAO doctorDAO = new DoctorDAO();
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || action.equals("/")) {
                request.setAttribute("doctors", doctorDAO.getAllDoctors());
                request.getRequestDispatcher("/WEB-INF/views/doctorList.jsp").forward(request, response);
            } else if (action.equals("/new")) {
                List<Department> departments = departmentDAO.getAllDepartments();
                request.setAttribute("departments", departments);
                request.getRequestDispatcher("/WEB-INF/views/doctorForm.jsp").forward(request, response);
            } else if (action.equals("/edit")) {
                int id = Integer.parseInt(request.getParameter("id"));
                Doctor doctor = doctorDAO.getDoctorById(id);
                List<Department> departments = departmentDAO.getAllDepartments();
                request.setAttribute("doctor", doctor);
                request.setAttribute("departments", departments);
                request.getRequestDispatcher("/WEB-INF/views/doctorForm.jsp").forward(request, response);
            } else if (action.equals("/delete")) {
                int id = Integer.parseInt(request.getParameter("id"));
                doctorDAO.deleteDoctor(id);
                response.sendRedirect(request.getContextPath() + "/doctor/");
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
                Doctor d = new Doctor();
                d.setName(request.getParameter("name"));
                d.setSpecialty(request.getParameter("specialty"));
                d.setDeptId(Integer.parseInt(request.getParameter("deptId")));
                doctorDAO.insertDoctor(d);
                response.sendRedirect(request.getContextPath() + "/doctor/");
            } else if (action.equals("/update")) {
                Doctor d = new Doctor();
                d.setDoctorId(Integer.parseInt(request.getParameter("doctorId")));
                d.setName(request.getParameter("name"));
                d.setSpecialty(request.getParameter("specialty"));
                d.setDeptId(Integer.parseInt(request.getParameter("deptId")));
                doctorDAO.updateDoctor(d);
                response.sendRedirect(request.getContextPath() + "/doctor/");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}