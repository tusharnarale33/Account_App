<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Detail Form</title>
</head>
<body>
<h2>Add Account Details</h2>
<form action="/addAcountDetail">
    <label for="id">ID:</label><br>
    <input type="text" id="id" name="id" placeholder="Enter ID"><br><br>

    <label for="name">Name:</label><br>
    <input type="text" id="name" name="name" placeholder="Enter Name"><br><br>

    <label for="balance">Balance:</label><br>
    <input type="text" id="balance" name="balance" placeholder="Enter Balance"><br><br>

    <label for="address">Address:</label><br>
    <input type="text" id="address" name="address" placeholder="Enter Address"><br><br>

    <label for="dateOfCreation">Date of Creation:</label><br>
    <input type="text" id="dateOfCreation" name="dateOfCreation" placeholder="Enter Date of Creation"><br><br>

    <label for="type">Type:</label><br>
    <input type="text" id="type" name="type" placeholder="Enter Type"><br><br>

    <label for="minbalance">Min Balance:</label><br>
    <input type="text" id="minbalance" name="minbalance" placeholder="Enter Min-Balance"><br><br>

    <label for="status">Status:</label><br>
    <input type="text" id="status" name="status" placeholder="Enter Status"><br><br>

    <input type="submit" value="Add"><br><br>
</form>
</body>
</html>
