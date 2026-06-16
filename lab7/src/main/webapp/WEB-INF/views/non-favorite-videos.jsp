<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Video không có yêu thích</title>
</head>
<body>
    <jsp:include page="header.jsp" />
    <h2>Danh sách video không có yêu thích</h2>
    <c:if test="${empty videos}">
        <p>Không có video nào chưa được yêu thích.</p>
    </c:if>
    <c:if test="${not empty videos}">
        <table border="1">
            <tr><th>Id</th><th>Title</th><th>Views</th><th>Active</th></tr>
            <c:forEach var="v" items="${videos}">
                <tr><td>${v.id}</td><td>${v.title}</td><td>${v.views}</td><td>${v.active ? 'Có' : 'Không'}</td></tr>
            </c:forEach>
        </table>
    </c:if>
</body>
</html>