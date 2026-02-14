<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="${empty food ? 'Новый продукт' : 'Редактирование продукта'}">
  <jsp:attribute name="body">
    <h3><c:out value="${empty food ? 'Новый продукт' : 'Редактирование продукта'}"/></h3>

    <c:if test="${not empty error}">
      <div class="alert alert-danger"><c:out value="${error}"/></div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/foods/save">
      <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
      <c:if test="${not empty food}">
        <input type="hidden" name="id" value="${food.id}">
      </c:if>
      <c:if test="${not empty param.returnTo}">
        <input type="hidden" name="returnTo" value="${param.returnTo}">
      </c:if>

      <div class="form-group">
        <label>Название</label>
        <input type="text" name="name" value="${food.name}" required>
      </div>

      <div class="form-group">
        <label>Калории (ккал/100г)</label>
        <input type="number" name="calories" value="${food.calories}" min="0" step="1" required>
      </div>

      <div class="row" style="gap:.75rem">
        <div class="form-group" style="flex:1">
          <label>Белки (г/100г)</label>
          <input type="number" name="proteinG" value="${food.proteinG}" min="0" step="0.1" required>
        </div>
        <div class="form-group" style="flex:1">
          <label>Жиры (г/100г)</label>
          <input type="number" name="fatG" value="${food.fatG}" min="0" step="0.1" required>
        </div>
        <div class="form-group" style="flex:1">
          <label>Углеводы (г/100г)</label>
          <input type="number" name="carbsG" value="${food.carbsG}" min="0" step="0.1" required>
        </div>
      </div>

      <div class="form-check">
        <input id="isPublicFood" type="checkbox" name="isPublic"
               <c:if test="${not empty food and food['public']}">checked</c:if>>
        <label for="isPublicFood">Публичный продукт</label>
      </div>

      <div class="form-actions" style="margin-top:1rem">
        <button type="submit" class="btn btn-primary">Сохранить</button>
        <a class="btn" href="${pageContext.request.contextPath}${empty param.returnTo ? '/foods/list' : param.returnTo}">Отмена</a>
      </div>
    </form>

    <style>
      .form-check{
        display:flex; align-items:center; gap:.5rem;
        margin-top:.25rem; margin-bottom:.75rem;
      }
      .form-check input[type="checkbox"]{
        width:1.1rem; height:1.1rem; margin:0;
      }
      .form-check label{ line-height:1.1rem; user-select:none; }
    </style>
  </jsp:attribute>
</t:layout>
