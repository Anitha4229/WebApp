<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Exam Score</title>
</head>
<body style="text-align:center;">
    <h2>Add Exam Score</h2>
    <form action="addExamScore" method="post">
        <p>Student Name: <input type="text" name="name" required></p>
        <p>Class Name: <input type="text" name="className" required></p>
        <p>Subject: <input type="text" name="subject" required></p>
        <p>Score: <input type="number" name="score" step="0.01" required></p>
        <input type="submit" value="Add Score">
    </form>
    <br><a href="index.jsp">⬅ Back to Home</a>
</body>
</html>
