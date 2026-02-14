<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="Рецепты">
  <jsp:attribute name="body">
    <div class="row between mb">
      <form method="get" action="${pageContext.request.contextPath}/recipes/list" class="row gap">
        <input type="text" name="q" value="${param.q}" placeholder="Поиск рецептов..." />
        <button class="btn">Найти</button>
        <c:if test="${not empty param.q}">
          <a class="btn btn-outline" href="${pageContext.request.contextPath}/recipes/list">Сбросить</a>
        </c:if>
      </form>

      <a
              class="btn btn-primary btn-small"
              href="${pageContext.request.contextPath}/recipes/edit"
              style="align-self:flex-start; padding:8px 16px; font-size:0.9rem; line-height:1.2; height:auto;"
      >Создать рецепт</a>
    </div>

    <c:if test="${not empty error}">
      <div class="alert alert-danger" style="margin-bottom:12px;">⚠️ ${error}</div>
    </c:if>

    <div class="table-wrap">
      <table class="table">
        <thead>
        <tr>
          <th>ID</th>
          <th>Название</th>
          <th>Описание</th>
          <th>Ингредиенты</th>
          <th>Публичный</th>
          <th style="width:210px;"></th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
          <c:when test="${not empty recipes}">
            <c:forEach var="r" items="${recipes}">
              <tr>
                <td>${r.id}</td>
                <td>
                  <a href="${pageContext.request.contextPath}/recipes/edit?id=${r.id}" title="Открыть">${r.name}</a>
                </td>
                <td><c:out value="${r.description}"/></td>
                <td>
                  <c:choose>
                    <c:when test="${not empty r.ingredientNames}">
                      <details>
                        <summary>Показать (${fn:length(r.ingredientNames)})</summary>
                        <ul style="margin:6px 0 0; padding-left:18px;">
                          <c:forEach var="entry" items="${r.ingredientNames}">
                            <li><strong>${entry.key}</strong> — ${entry.value} г</li>
                          </c:forEach>
                        </ul>
                      </details>
                    </c:when>
                    <c:otherwise>—</c:otherwise>
                  </c:choose>
                </td>
                <td><c:out value="${r['public'] ? 'да' : 'нет'}"/></td>
                <td class="row gap">
                  <c:choose>
                    <c:when test="${r.ownerId == sessionScope.userId}">
                      <a class="btn btn-small" href="${pageContext.request.contextPath}/recipes/edit?id=${r.id}">Редактировать</a>
                      <form method="post" action="${pageContext.request.contextPath}/recipes/delete" onsubmit="return confirm('Удалить рецепт «${r.name}»?')">
                        <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
                        <input type="hidden" name="id" value="${r.id}">
                        <button class="btn btn-small btn-danger" type="submit">Удалить</button>
                      </form>
                    </c:when>
                    <c:otherwise>
                      <a class="btn btn-small" href="${pageContext.request.contextPath}/recipes/edit?id=${r.id}">Открыть</a>
                    </c:otherwise>
                  </c:choose>
                </td>
              </tr>
            </c:forEach>
          </c:when>
          <c:otherwise>
            <tr><td colspan="6" class="muted">Рецепты не найдены.</td></tr>
          </c:otherwise>
        </c:choose>
        </tbody>
      </table>
    </div>
  </jsp:attribute>
</t:layout>
