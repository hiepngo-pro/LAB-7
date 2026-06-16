<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tìm người dùng thích video</title>
</head>
<body>
    <jsp:include page="header.jsp" />
    <h2>Tìm người dùng thích một video</h2>
    <form action="${pageContext.request.contextPath}/searchUsersByVideo" method="post">
        Video ID: <input type="text" name="videoId" value="${videoId}" required/>
        <button type="submit">Tìm</button>
    </form>
    <c:if test="${not empty users}">
        <h3>Kết quả cho video ${videoId}</h3>
        <table border="1">
            <tr><th>Username</th><th>Fullname</th><th>Email</th><th>Role</th></tr>
            <c:forEach var="u" items="${users}">
                <tr><td>${u.id}</td><td>${u.fullname}</td><td>${u.email}</td><td>${u.admin ? 'Admin' : 'User'}</td></tr>
            </c:forEach>
        </table>
    </c:if>
</body>
</html>