<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:layout title="Админка — пользователи">
  <jsp:attribute name="body">
    <h3>Пользователи</h3>
    <div class="table-wrap"><table class="table">
      <thead><tr><th>ID</th><th>Email</th><th>Имя</th><th>Роль</th><th>Сменить роль</th></tr></thead>
      <tbody>
      <c:forEach var="u" items="${users}">
          <tr>
            <td>${u.id}</td><td>${u.email}</td><td>${u.fullName}</td><td>${u.role}</td>
            <td class="row">
              <form method="post" action="${pageContext.request.contextPath}/admin/setRole" style="display:inline">
                <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}"/>
                <input type="hidden" name="id" value="${u.id}"/>
                <input type="hidden" name="role" value="USER"/>
                <button class="btn btn-small" type="submit">USER</button>
              </form>
              <form method="post" action="${pageContext.request.contextPath}/admin/setRole" style="display:inline">
                <input type="hidden" name="csrfToken" value="${sessionScope.CSRF_TOKEN}"/>
                <input type="hidden" name="id" value="${u.id}"/>
                <input type="hidden" name="role" value="ADMIN"/>
                <button class="btn btn-small" type="submit">ADMIN</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </tbody></table></div>
  </jsp:attribute>
</t:layout>