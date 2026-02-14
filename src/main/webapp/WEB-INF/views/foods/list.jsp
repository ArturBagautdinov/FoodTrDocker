<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout title="Продукты">
  <jsp:attribute name="body">
    <div class="row between center mb">
      <h3>Продукты</h3>
      <a class="btn btn-primary" href="${pageContext.request.contextPath}/foods/edit">Добавить</a>
    </div>

    <c:if test="${not empty error}">
      <div class="alert alert-danger" style="margin-bottom:12px;">⚠️ ${error}</div>
    </c:if>

    <form class="row mb" method="get" action="${pageContext.request.contextPath}/foods/list">
      <input class="flex-1" name="q" value="${param.q}" placeholder="Поиск..."/><button class="btn">Найти</button>
    </form>

    <div class="table-wrap"><table class="table">
      <thead><tr><th>Название</th><th>Ккал</th><th>Б</th><th>Ж</th><th>У</th><th></th></tr></thead>
      <tbody>
      <c:forEach var="f" items="${foods}">
          <tr>
            <td>${f.name}</td><td>${f.calories}</td><td>${f.proteinG}</td><td>${f.fatG}</td><td>${f.carbsG}</td>
            <td class="text-right">
              <a class="btn btn-small" href="${pageContext.request.contextPath}/foods/edit?id=${f.id}">Изм.</a>
              <a class="btn btn-small btn-danger" href="${pageContext.request.contextPath}/foods/delete?id=${f.id}" onclick="return confirm('Удалить?')">Удал.</a>
            </td>
          </tr>
        </c:forEach>
      </tbody></table></div>
  </jsp:attribute>
</t:layout>
