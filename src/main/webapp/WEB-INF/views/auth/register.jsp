<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Регистрация — FoodTracker</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head>
<body class="centered">
<div class="card wide">
  <h1 class="h4">Регистрация</h1>

  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/auth/register" class="grid-2">
    <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}"/>

    <div>
      <label>Полное имя</label>
      <input name="fullName" required/>
    </div>

    <div>
      <label>Email</label>
      <input name="email" type="email" required/>
    </div>

    <div>
      <label>Пол</label>
      <select name="gender">
        <option value="M">М</option>
        <option value="F">Ж</option>
      </select>
    </div>

    <div class="span-2">
      <label>Пароль</label>
      <input name="password" type="password" required/>
    </div>

    <div class="span-2">
      <button class="btn btn-primary w-100">Зарегистрироваться</button>
    </div>
  </form>

  <div class="muted mt-2">
    Уже есть аккаунт? <a href="${pageContext.request.contextPath}/auth/login">Войти</a>
  </div>
</div>
</body>
</html>
