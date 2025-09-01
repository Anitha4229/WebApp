<%-- The key fix is adding isELIgnored="false" to the page directive below --%>
<%@ page isELIgnored="false" contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Dashboard</title>
    <style>
        body { font-family: sans-serif; }
        table { border-collapse: collapse; width: 80%; margin: 20px auto; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .container { width: 80%; margin: auto; }
        .btn { padding: 8px 12px; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; display: inline-block; margin: 2px; color: white; }
        .btn-manage { background-color: #008CBA; } /* Blue */
        .btn-delete { background-color: #f44336; } /* Red */
        .form-inline { display: inline; }
        .add-student-form { background-color: #f9f9f9; padding: 20px; border-radius: 5px; margin-top: 20px; }
        .add-student-form input { padding: 8px; margin: 5px; }
    </style>
</head>
<body>

<div class="container">
    <h2 style="text-align:center;">Student Dashboard</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Class</th>
                <th>Total Score</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="summary" items="${studentSummaries}">
                <tr>
                    <td>${summary.studentId}</td>
                    <td>${summary.studentName}</td>
                    <td>${summary.className}</td>
                    <td>${summary.totalScore}</td>
                    <td>
                        <a href="manageScores?studentId=${summary.studentId}" class="btn btn-manage">Manage Scores</a>
                        
                        <form action="deleteStudent" method="post" class="form-inline" onsubmit="return confirm('Are you sure you want to delete this student and all their scores?');">
                            <input type="hidden" name="studentId" value="${summary.studentId}">
                            <button type="submit" class="btn btn-delete">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div class="add-student-form">
        <h3>Add New Student Record</h3>
        <form action="addExamScore" method="post">
             <p>Student Name: <input type="text" name="name" required></p>
             <p>Class Name: <input type="text" name="className" required></p>
             <p>Subject: <input type="text" name="subject" required></p>
             <p>Score: <input type="number" name="score" step="0.01" required></p>
             <input type="submit" value="Add New Student with Score">
        </form>
    </div>
</div>

</body>
</html>