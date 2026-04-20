<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Result</title>

<style>
.container {
    width: 350px;
    margin: 50px auto;
    border: 1px solid #ccc;
    padding: 20px;
}
.pass { color: green; }
.fail { color: red; }
</style>
</head>

<body>
<div class="container">

<h2>Student Result</h2>

<p><b><%= request.getAttribute("message") %></b></p>

<% if(request.getAttribute("name") != null) { %>

<p>Roll No: <%= request.getAttribute("roll") %></p>
<p>Name: <%= request.getAttribute("name") %></p>

<%
int[] marks = (int[]) request.getAttribute("marks");
for(int i=0;i<marks.length;i++){
%>
<p>Subject <%= i+1 %>: <%= marks[i] %></p>
<% } %>

<p>Average: <%= request.getAttribute("average") %></p>

<p class="<%= request.getAttribute("result").equals("PASS") ? "pass" : "fail" %>">
Result: <%= request.getAttribute("result") %>
</p>

<% } %>

<br>
<a href="index.jsp">Back to Form</a>

</div>
</body>
</html>