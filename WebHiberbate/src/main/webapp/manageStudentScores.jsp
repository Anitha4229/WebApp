<%-- The key fix is adding isELIgnored="false" to the page directive below --%>
<%@ page isELIgnored="false" contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Manage Scores for ${student.name}</title>
    <style>
        /* Using similar styles as listStudents.jsp for consistency */
        body { font-family: sans-serif; }
        table { border-collapse: collapse; width: 60%; margin: 20px auto; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #008CBA; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .container { width: 60%; margin: auto; }
        .btn-update { padding: 5px 10px; background-color: #ff9800; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .form-section { background-color: #f9f9f9; padding: 20px; border-radius: 5px; margin-top: 20px; }
        .form-section input { padding: 8px; margin: 5px; }
    </style>
</head>
<body>

<div class="container">
    <h2 style="text-align:center;">Manage Scores for ${student.name} (${student.className})</h2>

    <h3>Existing Scores</h3>
    <table>
        <thead>
            <tr>
                <th>Subject</th>
                <th>Score</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="score" items="${student.examScores}">
                <tr>
                    <form action="updateExamScore" method="post">
                        <td>${score.subject}</td>
                        <td>
                            <input type="number" name="score" value="${score.score}" step="0.01" required>
                        </td>
                        <td>
                            <input type="hidden" name="examScoreId" value="${score.id}">
                            <input type="hidden" name="studentId" value="${student.id}">
                            <button type="submit" class="btn-update">Update</button>
                        </td>
                    </form>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <div class="form-section">
        <h3>Add New Score</h3>
        <form action="addExamScore" method="post">
            <%-- This hidden input will now be processed correctly --%>
            <input type="hidden" name="studentId" value="${student.id}">
            <p>Subject: <input type="text" name="subject" required></p>
            <p>Score: <input type="number" name="score" step="0.01" required></p>
            <input type="submit" value="Add Score">
        </form>
    </div>
    
    <div style="text-align:center; margin-top: 20px;">
        <a href="listStudents">⬅️ Back to Dashboard</a>
    </div>
</div>

</body>
</html>