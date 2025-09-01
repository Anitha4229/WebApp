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
import com.vignan.ExamScore;

@WebServlet("/updateExamScore")
public class UpdateExamScoreServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int examScoreId = Integer.parseInt(request.getParameter("examScoreId"));
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        double newScore = Double.parseDouble(request.getParameter("score"));
        
        Transaction tx = null;
        try (Session session = FactoryProvider.getFactory().openSession()) {
            tx = session.beginTransaction();
            
            ExamScore examScore = session.get(ExamScore.class, examScoreId);
            
            if (examScore != null) {
                examScore.setScore(newScore);
                session.merge(examScore); // Use merge for detached entities
            }
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new ServletException("Error updating score", e);
        }
        
        // Redirect back to the student's score management page
        response.sendRedirect("manageScores?studentId=" + studentId);
    }
}