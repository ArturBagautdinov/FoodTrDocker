<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout title="Дневник питания">
  <jsp:attribute name="body">
    <h3>Дневник питания</h3>
    <form class="row mb" method="get" action="${pageContext.request.contextPath}/consumption/list">
      <label>Дата</label>
      <input type="date" name="date" value="${date}"/>
      <button class="btn">Обновить</button>
    </form>

    <div class="card">
      <h4>Добавить запись</h4>
      <form method="post" action="${pageContext.request.contextPath}/consumption">
        <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}"/>
        <input type="hidden" name="date" value="${date}"/>
        <div class="grid-3">
          <div>
            <label>Тип</label>
            <select name="itemType" id="itemType" onchange="toggleItemSelect()">
              <option value="FOOD">Продукт</option>
              <option value="RECIPE">Рецепт</option>
            </select>
          </div>
          <div id="foodSelect">
            <label>Продукт</label>
            <select name="itemId">
              <c:forEach var="f" items="${foods}">
                <option value="${f.id}">${f.name}</option>
              </c:forEach>
            </select>
          </div>
          <div id="recipeSelect" style="display:none">
            <label>Рецепт</label>
            <select name="itemId">
              <c:forEach var="r" items="${recipes}">
                <option value="${r.id}">${r.name}</option>
              </c:forEach>
            </select>
          </div>
          <div class="span-2">
            <label>Граммы</label>
            <input name="amountG" type="number" step="0.1" required/>
          </div>
        </div>
        <button class="btn btn-primary mt">Добавить</button>
      </form>
    </div>

    <div class="table-wrap mt">
      <table class="table">
        <thead>
        <tr>
          <th>#</th>
          <th>Тип</th>
          <th>Название</th>
          <th>Граммы</th>
          <th></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="e" items="${entries}">
            <tr>
              <td>${e.id}</td>
              <td>
                <c:choose>
                  <c:when test="${e.itemType == 'FOOD'}">Продукт</c:when>
                  <c:when test="${e.itemType == 'RECIPE'}">Рецепт</c:when>
                  <c:otherwise>${e.itemType}</c:otherwise>
                </c:choose>
              </td>
              <td>
                <c:choose>
                  <c:when test="${not empty e.itemName}">${e.itemName}</c:when>
                  <c:otherwise><span class="muted">— удалено —</span></c:otherwise>
                </c:choose>
              </td>
              <td>${e.amountG}</td>
              <td class="text-right">
                <a class="btn btn-small btn-danger"
                   href="${pageContext.request.contextPath}/consumption/delete?id=${e.id}&date=${date}"
                   onclick="return confirm('Удалить?')">Удал.</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>

    <div class="card mt">
      <b>Итого за день:</b>
      <div>Ккал: ${totals.calories}</div>
      <div>Белки: ${totals.protein} г</div>
      <div>Жиры: ${totals.fat} г</div>
      <div>Углеводы: ${totals.carbs} г</div>
    </div>

    <script>
      function toggleItemSelect() {
        var t = document.getElementById('itemType').value;
        document.getElementById('foodSelect').style.display   = (t === 'FOOD')   ? '' : 'none';
        document.getElementById('recipeSelect').style.display = (t === 'RECIPE') ? '' : 'none';
      }
      document.addEventListener('DOMContentLoaded', toggleItemSelect);
    </script>
  </jsp:attribute>
</t:layout>
