package com.coforge.training.hibernateweb.controller;

import java.io.IOException;

import com.coforge.training.hibernateweb.dao.StudentDAO;
import com.coforge.training.hibernateweb.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet1")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public RegisterServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String course = request.getParameter("course");

	        Student s = new Student();
	        s.setName(name);
	        s.setEmail(email);
	        s.setCourse(course);

	        int id = StudentDAO.register(s);

	        if (id > 0) {
	            request.setAttribute("studentName", name);
	            RequestDispatcher rd = request.getRequestDispatcher("./success.jsp");
	            rd.forward(request, response);
	        } else {
	            response.getWriter().println("Error saving student!");
	        }

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
