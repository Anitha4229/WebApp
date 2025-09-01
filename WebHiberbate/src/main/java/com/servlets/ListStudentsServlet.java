package com.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import com.helper.FactoryProvider;
import com.viewmodel.StudentScoreSummary;

@WebServlet("/listStudents")
public class ListStudentsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try (Session session = FactoryProvider.getFactory().openSession()) {
            
            // Key Change: Single, efficient HQL query using a constructor expression.
            // This query creates a StudentScoreSummary object for each result row.
            String hql = "SELECT new com.viewmodel.StudentScoreSummary(s.id, s.name, s.className, COALESCE(SUM(e.score), 0.0)) " +
                         "FROM Student s LEFT JOIN s.examScores e " +
                         "GROUP BY s.id, s.name, s.className " +
                         "ORDER BY s.name";

            List<StudentScoreSummary> studentSummaries = session.createQuery(hql, StudentScoreSummary.class).getResultList();

            request.setAttribute("studentSummaries", studentSummaries);
            request.getRequestDispatcher("listStudents.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            // In a real app, you'd redirect to an error page.
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error fetching student data.");
        }
    }
}