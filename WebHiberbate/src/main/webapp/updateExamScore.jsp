<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Exam Score</title>
</head>
<body style="text-align:center;">
    <h2>Update Exam Score</h2>
    <form action="updateExamScore" method="post">
        <p>Student ID: <input type="number" name="studentId" required></p>
        <p>Subject: <input type="text" name="subject" required></p>
        <p>New Score: <input type="number" name="score" step="0.01" required></p>
        <input type="submit" value="Update Score">
    </form>
    <br><a href="index.jsp">⬅ Back to Home</a>
</body>
</html>
