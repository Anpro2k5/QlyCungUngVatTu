package com.btljsp.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.UserDAO;
import com.btljsp.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    req.getRequestDispatcher("/login.jsp").forward(req, resp);
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
      throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String username = req.getParameter("username");
    String password = req.getParameter("password");

    User u = new UserDAO().login(username, password);
    if (u == null) {
      req.setAttribute("error", "Sai tài khoản hoặc mật khẩu");
      req.getRequestDispatcher("/login.jsp").forward(req, resp);
      return;
    }
    req.getSession(true).setAttribute("user", u);
    resp.sendRedirect(req.getContextPath() + "/"); // quay về index.jsp -> redirect /login
  }
}
