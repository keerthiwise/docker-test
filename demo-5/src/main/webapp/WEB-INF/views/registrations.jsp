<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ include file="menu.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>registration</title>
</head>
<body>

<h2> enter the details</h2>
<form action="saveRegistrations" method="post">
<pre>
name <input type="text" name="name" />
Email <input type="text" name="emailId" />
Mobile <input type="text" name="mobile" />


<input type="submit" value="save"/>

</pre>

</form>
${msg}

</body> 
</html>