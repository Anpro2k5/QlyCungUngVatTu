<%@ page import="java.sql.*,com.btljsp.utils.DBConnection" %>
<%@ page contentType="text/plain; charset=UTF-8" pageEncoding="UTF-8" %>
<%
try (Connection con = DBConnection.getConnection();
     Statement st = con.createStatement()) {

    out.println("contextPath = " + request.getContextPath());

    ResultSet rs = st.executeQuery("SELECT DATABASE()");
    if (rs.next()) out.println("DATABASE() = " + rs.getString(1));

    rs = st.executeQuery("SHOW TABLES LIKE 'users'");
    out.println("users table = " + (rs.next() ? "FOUND" : "NOT FOUND"));

    try {
        rs = st.executeQuery("SHOW COLUMNS FROM users");
        out.println("== columns(users) ==");
        while (rs.next()) {
            out.println(" - " + rs.getString("Field") + " : " + rs.getString("Type"));
        }
    } catch (Exception ex) {
        out.println("SHOW COLUMNS FROM users => " + ex.getMessage());
    }

    try {
        // SỬA TẠI ĐÂY: dùng user_id AS id để tương thích với DAO/model
        rs = st.executeQuery(
            "SELECT user_id AS id, username, role FROM users ORDER BY user_id LIMIT 5"
        );
        out.println("== top users ==");
        while (rs.next()) {
            out.println("# " + rs.getInt("id") + " | "
                           + rs.getString("username") + " | "
                           + rs.getString("role"));
        }
    } catch (Exception ex) {
        out.println("SELECT top users => " + ex.getMessage());
    }

} catch (Exception e) {
    e.printStackTrace(new java.io.PrintWriter(out));
}
%>
