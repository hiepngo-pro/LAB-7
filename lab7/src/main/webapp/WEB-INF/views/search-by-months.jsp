<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tìm video theo tháng</title>
</head>
<body>
    <jsp:include page="header.jsp" />
    <h2>Tìm video được thích trong các tháng</h2>
    <form action="${pageContext.request.contextPath}/searchByMonths" method="post">
        <label>Chọn tháng (giữ Ctrl để chọn nhiều):</label><br/>
        <select name="months" multiple size="12">
            <option value="1">Tháng 1</option>
            <option value="2">Tháng 2</option>
            <option value="3">Tháng 3</option>
            <option value="4">Tháng 4</option>
            <option value="5">Tháng 5</option>
            <option value="6">Tháng 6</option>
            <option value="7">Tháng 7</option>
            <option value="8">Tháng 8</option>
            <option value="9">Tháng 9</option>
            <option value="10">Tháng 10</option>
            <option value="11">Tháng 11</option>
            <option value="12">Tháng 12</option>
        </select><br/>
        <button type="submit">Tìm</button>
    </form>
    <c:if test="${not empty selectedMonths}">
        <h3>Kết quả cho tháng: ${selectedMonths}</h3>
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