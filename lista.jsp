<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"
uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<a href="create">Create Avioane</a>
<br/>

<br/>Avioanele sunt<br/>

<table border=1>
<tr>
	<th>Id</th>
	<th>Nume</th>
	<th>Tip</th>
</tr>
<c:forEach var="m" items="${listaAvioane}"> 
<tr>
	<td><c:out value="${m.id}"/></td>
	<td><c:out value="${m.nume}"/></td>
	<td><c:out value="${m.tip}"/></td>	
<td><a href ="mese?id=${m.id}">Detalii</a></td>
<td><a href ="mese?id=${m.id}">Insereaza</a></td>

 </tr>
</c:forEach>
</table>



</body>
</html>