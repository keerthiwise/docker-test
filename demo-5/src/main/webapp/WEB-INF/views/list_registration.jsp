<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix = "x" uri = "http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<body>

<x:out value="100"></x:out>
<x.out var="${c}"></x.out>

<table>

<tr>
<th>name</th>
<th>email</th>
<th>mobile</th>
<th>delete</th>


</tr>
	<tr>
		<td>${registrations.name }
		</td>
	<td>${registrations.email }
		</td>
	<td>${registrations.mobile }
		</td>
	</tr>
	<td><a href="deleteReg?id=${registrations.id}">delete</a></td> 


</table>

</body>
</html>