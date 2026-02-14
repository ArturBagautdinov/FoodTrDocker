<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="Админка — рецепты">
  <jsp:attribute name="body">
    <h3>Все рецепты</h3>

    <div class="table-wrap">
      <table class="table">
        <thead>
        <tr>
          <th>ID</th>
          <th>Название</th>
          <th>Описание</th>
          <th>Ингредиентов</th>
          <th>Публичный</th>
          <th></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="r" items="${recipes}">
          <tr>
            <td>${r.id}</td>
            <td>${r.name}</td>
            <td><c:out value="${r.description}"/></td>
            <td><c:out value="${fn:length(r.ingredients)}"/></td>
            <td><c:out value="${r['public'] ? 'да' : 'нет'}"/></td>
            <td class="row">
              <a class="btn btn-small"
                 href="${pageContext.request.contextPath}/recipes/edit?id=${r.id}&returnTo=/admin/recipes">Редактировать</a>
              <form method="post" action="${pageContext.request.contextPath}/recipes/delete" style="display:inline">
                <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
                <input type="hidden" name="id" value="${r.id}">
                <input type="hidden" name="returnTo" value="/admin/recipes">
                <button class="btn btn-small btn-danger" type="submit"
                        onclick="return confirm('Удалить рецепт #${r.id}?')">Удалить</button>
              </form>
            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>
    </div>
  </jsp:attribute>
</t:layout>
