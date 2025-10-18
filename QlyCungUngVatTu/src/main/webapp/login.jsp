<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
  String ctx = request.getContextPath();
  String err = (String) request.getAttribute("error");
%>
<!doctype html>
<html lang="vi">
<head><meta charset="utf-8"><title>Đăng nhập</title></head>
<body>
  <h2>Đăng nhập</h2>
  <% if (err != null) { %>
    <p style="color:red"><%= err %></p>
  <% } %>
  <form method="post" action="<%= ctx %>/login">
    <label>Tài khoản:</label>
    <input type="text" name="username" required>
    <br>
    <label>Mật khẩu:</label>
    <input type="password" name="password" required>
    <br>
    <button type="submit">Đăng nhập</button>
  </form>
</body>
</html>
