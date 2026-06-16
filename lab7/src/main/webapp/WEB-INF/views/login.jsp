<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Đăng nhập</title>
    <style>
        .error { color: red; }
    </style>
</head>
<body>
    <h2>Đăng nhập hệ thống</h2>
    <c:if test="${not empty message}">
        <p class="error">${message}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/login" method="post">
        Tên đăng nhập: <input type="text" name="username" required/><br/>
        Mật khẩu: <input type="password" name="password" required/><br/>
        <button type="submit">Đăng nhập</button>
    </form>
</body>
</html>