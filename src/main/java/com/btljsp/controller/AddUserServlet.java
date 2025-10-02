package com.btljsp.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

import com.btljsp.dao.UserDAO;
import com.btljsp.model.User;

@WebServlet("/user/add")
public class AddUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int nhanvienId = Integer.parseInt(req.getParameter("nhanvienId"));
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String role = req.getParameter("role");

            User u = new User();
            u.setNhanvienId(nhanvienId);
            u.setUsername(username);
            u.setPassword(password);
            u.setRole(role);

            UserDAO dao = new UserDAO();
            dao.addUser(u); // dùng đúng signature

            resp.sendRedirect(req.getContextPath() + "/user/list");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }
}
