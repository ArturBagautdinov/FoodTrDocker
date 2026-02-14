<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html lang="ru"><head>
<meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Вход — FoodTracker</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head><body class="centered">
<div class="card">
  <h1 class="h4">Вход</h1>
  <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
  <form method="post" action="${pageContext.request.contextPath}/auth/login">
    <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}"/>
    <label>Email</label><input name="email" type="email" required/>
    <label>Пароль</label><input name="password" type="password" required/>
    <button class="btn btn-primary">Войти</button>
  </form>
  <div class="muted mt-2">Нет аккаунта? <a href="${pageContext.request.contextPath}/auth/register">Регистрация</a></div>
</div>
</body></html>
