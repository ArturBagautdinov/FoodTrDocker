<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:layout title="Панель">
  <jsp:attribute name="body">
    <div class="grid-2 gap">
      <section class="card">
        <h3>Расчёт суточной нормы</h3><p class="muted">Mifflin–St Jeor</p>

        <form method="post" action="${pageContext.request.contextPath}/dashboard" class="grid-2" id="metricsForm">
          <div>
            <label for="gender">Пол</label>
            <select id="gender" name="gender">
              <option value="M" <c:if test="${d_gender == 'M'}">selected</c:if>>М</option>
              <option value="F" <c:if test="${d_gender == 'F'}">selected</c:if>>Ж</option>
            </select>
          </div>

          <div>
            <label for="age">Возраст</label>
            <input id="age" name="age" type="number" value="<c:out value='${d_age}'/>"/>
          </div>

          <div>
            <label for="weight">Вес (кг)</label>
            <input id="weight" name="weight" type="number" step="0.1" value="<c:out value='${d_weight}'/>"/>
          </div>

          <div>
            <label for="height">Рост (см)</label>
            <input id="height" name="height" type="number" value="<c:out value='${d_height}'/>"/>
          </div>

          <div class="span-2">
            <label for="activity">Активность</label>
            <select id="activity" name="activityLevel">
              <option value="1.2"   <c:if test="${d_activity == '1.2'}">selected</c:if>>Сидячий</option>
              <option value="1.375" <c:if test="${d_activity == '1.375'}">selected</c:if>>Лёгкая</option>
              <option value="1.55"  <c:if test="${empty d_activity or d_activity == '1.55'}">selected</c:if>>Средняя</option>
              <option value="1.725" <c:if test="${d_activity == '1.725'}">selected</c:if>>Активный</option>
              <option value="1.9"   <c:if test="${d_activity == '1.9'}">selected</c:if>>Очень активный</option>
            </select>
          </div>


          <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
          <div class="row span-2">
            <button class="btn btn-primary" type="button" onclick="calcCalories()">Посчитать</button>
            <button class="btn" type="submit">Сохранить параметры</button>
          </div>
        </form>

        <div id="calcResult" class="mt"></div>
      </section>

      <section class="card">
        <h3>Быстрые ссылки</h3>
        <div class="row">
          <a class="btn" href="${pageContext.request.contextPath}/foods/list">Продукты</a>
          <a class="btn" href="${pageContext.request.contextPath}/recipes/list">Рецепты</a>
          <a class="btn" href="${pageContext.request.contextPath}/consumption/list">Дневник</a>
        </div>
      </section>
    </div>

    <script>
      document.addEventListener('DOMContentLoaded', function(){
        try {
          var g = document.getElementById('gender')?.value;
          var a = document.getElementById('age')?.value;
          var w = document.getElementById('weight')?.value;
          var h = document.getElementById('height')?.value;
          if (g && a && w && h) { calcCalories(); }
        } catch(e) {}
      });
    </script>
  </jsp:attribute>
</t:layout>
