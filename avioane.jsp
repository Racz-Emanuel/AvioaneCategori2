<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"
uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h2>Detalii Avioane</h2>
	
	<p>  ID: <c:out value="${x.id}" />   </p>
	<p>  Nume: <c:out value="${x.nume}" />   </p>
	<p>  Tip: <c:out value="${x.tip}" />   </p>
</body>
</html>