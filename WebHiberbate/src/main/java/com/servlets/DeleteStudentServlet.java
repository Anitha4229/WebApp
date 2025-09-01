package com.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.helper.FactoryProvider;
import com.vignan.Student;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Key Change: Standardized parameter name to 'studentId'
        int studentId = Integer.parseInt(request.getParameter("studentId"));

        Transaction tx = null;
        try (Session session = FactoryProvider.getFactory().openSession()) {
            tx = session.beginTransaction();
            
            Student student = session.get(Student.class, studentId);
            if (student != null) {
                // The CascadeType.ALL on the Student entity handles deleting the associated ExamScore records.
                session.remove(student);
            }
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new ServletException("Error deleting student", e);
        }

        response.sendRedirect("listStudents");
    }
}