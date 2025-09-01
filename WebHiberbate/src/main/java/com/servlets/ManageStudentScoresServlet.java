package com.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import com.helper.FactoryProvider;
import com.vignan.Student;

@WebServlet("/manageScores")
public class ManageStudentScoresServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        
        try (Session session = FactoryProvider.getFactory().openSession()) {
            // Fetch the student and their scores (Hibernate will lazy-load them)
            Student student = session.get(Student.class, studentId);
            
            if (student != null) {
                // Eagerly initialize the collection to avoid LazyInitializationException in JSP
                student.getExamScores().size(); 
                request.setAttribute("student", student);
                request.getRequestDispatcher("manageStudentScores.jsp").forward(request, response);
            } else {
                response.sendRedirect("listStudents");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error fetching student scores.");
        }
    }
}