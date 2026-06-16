<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div style="background: #f0f0f0; padding: 10px; border-bottom: 1px solid #ccc;">
    <c:choose>
        <c:when test="${empty sessionScope.user}">
            <span>Chào bạn (chưa đăng nhập)</span>
            <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
        </c:when>
        <c:otherwise>
            <span>Chào ${sessionScope.user.fullname}</span>
            <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
            <c:if test="${sessionScope.user.admin}">
                <a href="${pageContext.request.contextPath}/admin/index">Quản trị</a>
            </c:if>
        </c:otherwise>
    </c:choose>
    <span style="float: right;">Số khách thăm: <strong>${applicationScope.visitors}</strong></span>
</div>
<hr/>