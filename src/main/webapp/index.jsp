<%--
  Created by IntelliJ IDEA.
  User: asus
  Date: 12/10/2026
  Time: 11:19 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
    <c:if test="${sqlStatement == null}">
        <c:set var="sqlStatement" value="select * from users" />
    </c:if>
    <h1>The SQL Gateway</h1>
    <p>Enter an SQL statement and click the Execute button.</p>

    <p><b>SQL statement:</b></p>
    <form action="sqlGateway" method="post">
    <textarea name="sqlStatement" cols="60"
              rows="8">${sqlStatement}</textarea>
            <input type="submit" value="Execute">
    </form>
    <p><b>SQL result:</b></p>
    ${sqlResult}
</body>
</html>
