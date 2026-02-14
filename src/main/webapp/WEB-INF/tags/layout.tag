<%@ tag language="java" description="Base layout" pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ attribute name="title" required="true" %>
<%@ attribute name="body"  fragment="true" required="true" %>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${title}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head>
<body>
<header class="topbar">
    <div class="container">
        <a class="brand" href="${pageContext.request.contextPath}/dashboard">FoodTracker</a>
        <nav class="nav">
            <c:choose>
                <c:when test="${sessionScope.role == 'ADMIN'}">
                    <a href="${pageContext.request.contextPath}/admin/users">Пользователи</a>
                    <a href="${pageContext.request.contextPath}/admin/foods">Все продукты</a>
                    <a href="${pageContext.request.contextPath}/admin/recipes">Все рецепты</a>
                    <a href="${pageContext.request.contextPath}/consumption/list">Дневник</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/foods/list">Продукты</a>
                    <a href="${pageContext.request.contextPath}/recipes/list">Рецепты</a>
                    <a href="${pageContext.request.contextPath}/consumption/list">Дневник</a>
                </c:otherwise>
            </c:choose>
        </nav>
        <div class="userbox">
            <span>${sessionScope.fullName}</span>
            <a class="btn btn-outline" href="${pageContext.request.contextPath}/auth/logout">Выйти</a>
        </div>
    </div>
</header>

<main class="container">
    <jsp:invoke fragment="body" />
</main>

<script src="${pageContext.request.contextPath}/assets/app.js"></script>
</body>
</html>
