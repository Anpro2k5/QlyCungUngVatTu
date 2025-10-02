<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>User Home</title></head>
<body>
<h2>Xin chào USER: ${sessionScope.username}</h2>
<p><a href="${pageContext.request.contextPath}/logout">Đăng xuất</a></p>
</body>
</html>
