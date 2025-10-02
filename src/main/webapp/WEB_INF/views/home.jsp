<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head><meta charset="utf-8"><title>Home</title></head>
<body>
  <h2>Xin chào, <c:out value="${sessionScope.user.username}" default="user"/></h2>
  <p>Role: <c:out value="${sessionScope.user.role}"/></p>
  <p><a href="${pageContext.request.contextPath}/logout">Đăng xuất</a></p>
</body>
</html>
