<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Trang quản trị</title>
</head>
<body>
    <jsp:include page="/WEB-INF/views/header.jsp" />
    <h2>Trang quản trị</h2>
    <p>Chỉ admin mới thấy được.</p>
    <p><a href="${pageContext.request.contextPath}/home">Về trang chủ</a></p>
</body>
</html>