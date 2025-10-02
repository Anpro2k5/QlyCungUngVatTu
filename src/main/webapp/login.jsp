<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head><meta charset="utf-8"><title>Đăng nhập</title></head>
<body>
  <h2>Đăng nhập</h2>
  <c:if test="${not empty error}">
    <div style="color:red">${error}</div>
  </c:if>
  <form method="post" action="${pageContext.request.contextPath}/login">
    <label>User: <input name="username" autofocus></label><br>
    <label>Pass: <input name="password" type="password"></label><br>
    <button type="submit">Đăng nhập</button>
  </form>
</body>
</html>
