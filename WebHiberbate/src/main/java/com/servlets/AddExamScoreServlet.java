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
import com.vignan.ExamScore;

@WebServlet("/addExamScore")
public class AddExamScoreServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Session session = FactoryProvider.getFactory().openSession();
        Transaction tx = null;
        
        // This parameter determines if we're adding to an existing student or creating a new one
        String studentIdParam = request.getParameter("studentId");
        
        try {
            tx = session.beginTransaction();
            
            String subject = request.getParameter("subject");
            double score = Double.parseDouble(request.getParameter("score"));
            
            Student student;
            // Case 1: Add score to an EXISTING student
            if (studentIdParam != null && !studentIdParam.isEmpty()) {
                int studentId = Integer.parseInt(studentIdParam);
                student = session.get(Student.class, studentId);
            } 
            // Case 2: Create a NEW student and add the score
            else {
                String studentName = request.getParameter("name");
                String className = request.getParameter("className");
                
                student = new Student();
                student.setName(studentName);
                student.setClassName(className);
                session.persist(student); // Persist the new student first
            }

            if (student != null) {
                ExamScore examScore = new ExamScore();
                examScore.setStudent(student);
                examScore.setSubject(subject);
                examScore.setScore(score);
                session.persist(examScore);
            }
            
            tx.commit();
            
            // Redirect back to the appropriate page
            if (studentIdParam != null && !studentIdParam.isEmpty()) {
                response.sendRedirect("manageScores?studentId=" + studentIdParam);
            } else {
                response.sendRedirect("listStudents");
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new ServletException("Error adding exam score", e);
        } finally {
            session.close();
        }
    }
}