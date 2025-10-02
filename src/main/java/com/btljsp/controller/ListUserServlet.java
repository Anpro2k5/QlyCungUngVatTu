package com.btljsp.controller;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.UserDAO;
import com.btljsp.model.User;
import com.btljsp.utils.DBConnection;

@WebServlet("/users")
public class ListUserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try (Connection conn = DBConnection.getConnection()) {
            UserDAO dao = new UserDAO(conn); // ← khớp constructor
            List<User> users = dao.getAllUsers(); // ← khớp method
            req.setAttribute("users", users);
            req.getRequestDispatcher("/WEB-INF/views/user-list.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
