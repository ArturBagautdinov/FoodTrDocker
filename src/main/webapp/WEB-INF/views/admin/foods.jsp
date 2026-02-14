<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="Админка — продукты">
  <jsp:attribute name="body">
    <h3>Все продукты</h3>

    <div class="table-wrap">
      <table class="table">
        <thead>
        <tr>
          <th>ID</th>
          <th>Название</th>
          <th>Ккал</th>
          <th>Белки</th>
          <th>Жиры</th>
          <th>Углеводы</th>
          <th>Публичный</th>
          <th></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="f" items="${foods}">
          <tr>
            <td>${f.id}</td>
            <td>${f.name}</td>
            <td>${f.calories}</td>
            <td>${f.proteinG}</td>
            <td>${f.fatG}</td>
            <td>${f.carbsG}</td>
            <td><c:out value="${f['public'] ? 'да' : 'нет'}"/></td>
            <td class="row">
              <a class="btn btn-small"
                 href="${pageContext.request.contextPath}/foods/edit?id=${f.id}&returnTo=/admin/foods">Редактировать</a>

              <form method="post" action="${pageContext.request.contextPath}/foods/delete" style="display:inline">
                <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
                <input type="hidden" name="id" value="${f.id}">
                <input type="hidden" name="returnTo" value="/admin/foods">
                <button class="btn btn-small btn-danger" type="submit"
                        onclick="return confirm('Удалить продукт #${f.id}?')">Удалить</button>
              </form>
            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>
    </div>
  </jsp:attribute>
</t:layout>
