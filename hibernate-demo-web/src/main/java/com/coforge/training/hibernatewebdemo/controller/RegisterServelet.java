package com.coforge.training.hibernatewebdemo.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


import com.coforge.training.hibernatewebdemo.dao.Studentdao;
import com.coforge.training.hibernatewebdemo.model.Student;

/**
 * Servlet implementation class RegisterServelet
 */
@WebServlet("/RegisterServlet")
public class RegisterServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public RegisterServelet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String name = request.getParameter("name");
	        String email = request.getParameter("email");
	        String course = request.getParameter("course");
	        String password = request.getParameter("password");
	        Student s = new Student();
	        s.setName(name);
	        s.setEmail(email);
	        s.setCourse(course);
	        s.setPassword(password);
	        int id = Studentdao.register(s);

	        if (id > 0) {
	            request.setAttribute("studentName", name);
	            RequestDispatcher rd = request.getRequestDispatcher("success.jsp");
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
