<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Trang chủ</title>
</head>
<body>
    <jsp:include page="header.jsp" />
    <h2>Chào mừng đến với ứng dụng PolyOE</h2>
    <p>Đây là trang chủ. Bạn có thể sử dụng các chức năng bên dưới:</p>
    <ul>
        <li><a href="${pageContext.request.contextPath}/video/byUser">Tìm video theo User</a></li>
        <li><a href="${pageContext.request.contextPath}/video/byKeyword">Tìm video theo từ khóa</a></li>
        <li><a href="${pageContext.request.contextPath}/video/byVideo">Tìm người dùng thích video</a></li>
        <li><a href="${pageContext.request.contextPath}/favoriteVideos">Video có yêu thích</a></li>
        <li><a href="${pageContext.request.contextPath}/nonFavoriteVideos">Video không yêu thích</a></li>
        <li><a href="${pageContext.request.contextPath}/reportLikes">Báo cáo lượt thích</a></li>
        <li><a href="${pageContext.request.contextPath}/random10">10 Video ngẫu nhiên</a></li>
        <li><a href="${pageContext.request.contextPath}/video/reportByYear">Thống kê theo năm</a></li>
        <li><a href="${pageContext.request.contextPath}/video/byDateRange">Tìm theo khoảng thời gian</a></li>
        <li><a href="${pageContext.request.contextPath}/video/byMonths">Tìm theo danh sách tháng</a></li>
    </ul>
</body>
</html>