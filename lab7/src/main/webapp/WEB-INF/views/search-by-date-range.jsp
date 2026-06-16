<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tìm video theo khoảng thời gian</title>
</head>
<body>
    <jsp:include page="header.jsp" />
    <h2>Tìm video được thích trong khoảng thời gian</h2>
    <form action="${pageContext.request.contextPath}/searchByDateRange" method="post">
        Từ ngày: <input type="date" name="minDate" value="${minDate}" required/> <br/>
        Đến ngày: <input type="date" name="maxDate" value="${maxDate}" required/> <br/>
        <button type="submit">Tìm</button>
    </form>
    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>
    <c:if test="${not empty videos}">
        <h3>Kết quả từ ${minDate} đến ${maxDate}</h3>
        <table border="1">
            <tr><th>Id</th><th>Title</th><th>Views</th><th>Active</th></tr>
            <c:forEach var="v" items="${videos}">
                <tr><td>${v.id}</td><td>${v.title}</td><td>${v.views}</td><td>${v.active ? 'Có' : 'Không'}</td></tr>
            </c:forEach>
        </table>
    </c:if>
</body>
</html>