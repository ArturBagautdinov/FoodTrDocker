<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout title="${empty recipe ? 'Новый рецепт' : 'Редактирование рецепта'}">
  <jsp:attribute name="body">
    <h3><c:out value="${empty recipe ? 'Новый рецепт' : 'Редактирование рецепта'}"/></h3>

    <c:if test="${not empty error}">
      <div class="alert alert-danger"><c:out value="${error}"/></div>
    </c:if>

    <c:if test="${empty allFoods}">
      <div class="alert alert-info">
          У вас пока нет доступных продуктов для выбора.
          <a href="${pageContext.request.contextPath}/foods/edit?returnTo=/recipes/edit">Добавьте продукт</a>.
      </div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/recipes/save">
        <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}">
        <c:if test="${not empty recipe}">
        <input type="hidden" name="id" value="${recipe.id}">
      </c:if>
        <c:if test="${not empty param.returnTo}">
        <input type="hidden" name="returnTo" value="${param.returnTo}">
      </c:if>

        <div class="form-group">
            <label>Название</label>
            <input type="text" name="name" value="${recipe.name}" required>
        </div>

        <div class="form-group">
            <label>Описание</label>
            <textarea name="description" rows="3">${recipe.description}</textarea>
        </div>

        <div class="form-check">
            <input id="isPublicRecipe" type="checkbox" name="isPublic"
                   <c:if test="${not empty recipe and recipe['public']}">checked</c:if>>
            <label for="isPublicRecipe">Публичный рецепт</label>
        </div>

        <template id="foodOptionsTemplate">
            <option value="">— выберите продукт —</option>
            <c:forEach var="food" items="${allFoods}">
          <option value="${food.name}"><c:out value="${food.name}"/></option>
        </c:forEach>
        </template>

        <div class="form-group">
            <label>Ингредиенты</label>

            <div id="ingredients" style="margin-bottom:.5rem">
          <c:forEach var="entry" items="${recipe.ingredients}">
            <div class="row ing-row" style="gap:.5rem;align-items:center;margin-bottom:.5rem">
                <select name="ingredientFoodName" required>
                    <option value="">— выберите продукт —</option>
                    <c:forEach var="food" items="${allFoods}">
                  <option value="${food.name}" <c:if test="${entry.key == food.id}">selected</c:if>>
                      <c:out value="${food.name}"/>
                  </option>
                </c:forEach>
                </select>
                <input type="number" name="ingredientAmountG" value="${entry.value}" placeholder="граммы" min="0" step="0.1" required>
                <button type="button" class="btn btn-small btn-outline btn-remove" onclick="this.parentElement.remove()">Удалить</button>
            </div>
          </c:forEach>

                <c:if test="${empty recipe || empty recipe.ingredients}">
            <div class="row ing-row" style="gap:.5rem;align-items:center;margin-bottom:.5rem">
                <select name="ingredientFoodName" required>
                    <option value="">— выберите продукт —</option>
                    <c:forEach var="food" items="${allFoods}">
                  <option value="${food.name}"><c:out value="${food.name}"/></option>
                </c:forEach>
                </select>
                <input type="number" name="ingredientAmountG" placeholder="граммы" min="0" step="0.1" required>
                <button type="button" class="btn btn-small btn-outline btn-remove" onclick="this.parentElement.remove()">Удалить</button>
            </div>
          </c:if>
            </div>

            <button type="button" class="btn" id="addIngBtn" <c:if test="${empty allFoods}">disabled</c:if>>Добавить ингредиент</button>
        </div>

        <div class="form-actions" style="margin-top:1rem">
            <button type="submit" class="btn btn-primary">Сохранить</button>
            <a class="btn" href="${pageContext.request.contextPath}${empty param.returnTo ? '/recipes/list' : param.returnTo}">Отмена</a>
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

        .btn-remove {
            background:#eee; color:#111; border:1px solid #ccc; cursor:pointer;
        }
        .btn-remove:hover { background:#ddd; }
    </style>

    <script>
        (function(){
            var addBtn = document.getElementById('addIngBtn');
            var wrap = document.getElementById('ingredients');
            var template = document.getElementById('foodOptionsTemplate');
            if (!addBtn || !wrap || !template) return;

            addBtn.addEventListener('click', function(){
                var opts = template.innerHTML.trim();
                var row = document.createElement('div');
                row.className = 'row ing-row';
                row.style.cssText = 'gap:.5rem;align-items:center;margin-bottom:.5rem';
                row.innerHTML =
                    '<select name="ingredientFoodName" required>' + opts + '</select>' +
                    '<input type="number" name="ingredientAmountG" placeholder="граммы" min="0" step="0.1" required>' +
                    '<button type="button" class="btn btn-small btn-outline btn-remove" onclick="this.parentElement.remove()">Удалить</button>';
                wrap.appendChild(row);
            });
        })();
    </script>
  </jsp:attribute>
</t:layout>
