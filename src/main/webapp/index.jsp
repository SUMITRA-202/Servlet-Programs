<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Student Result Form</title>

<script>
function validateForm() {
    let roll = document.forms["myForm"]["rollno"].value;
    let name = document.forms["myForm"]["studentname"].value;

    if (roll === "" || name === "") {
        alert("Roll No and Name are required");
        return false;
    }

    // Validate marks
    for (let i = 1; i <= 5; i++) {
        let mark = document.forms["myForm"]["sub" + i].value;

        if (mark === "" || isNaN(mark) || mark < 0 || mark > 100) {
            alert("Enter valid marks (0-100) for Subject " + i);
            return false;
        }
    }
    return true;
}
</script>

<style>
.container {
    width: 350px;
    margin: 50px auto;
    border: 1px solid #ccc;
    padding: 20px;
}
</style>
</head>

<body>
<div class="container">
<h2>Student Marks Entry</h2>

<form name="myForm" action="ResultServlet" method="post" onsubmit="return validateForm()">

Roll No: <input type="text" name="rollno"><br><br>
Name: <input type="text" name="studentname"><br><br>

Sub1: <input type="text" name="sub1"><br><br>
Sub2: <input type="text" name="sub2"><br><br>
Sub3: <input type="text" name="sub3"><br><br>
Sub4: <input type="text" name="sub4"><br><br>
Sub5: <input type="text" name="sub5"><br><br>

<input type="submit" value="Calculate Result">

</form>
</div>
</body>
</html>