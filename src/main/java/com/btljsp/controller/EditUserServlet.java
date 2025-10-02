// src/main/java/com/btljsp/controller/EditUserServlet.java
package com.btljsp.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.model.User;

@WebServlet(name="EditUserServlet", urlPatterns={"/user/edit"})
public class EditUserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User u = new User();
        u.setId(Integer.parseInt(req.getParameter("id")));  // <— dùng setId
        u.setNhanvienId(Integer.parseInt(req.getParameter("nhanvienId")));
        u.setUsername(req.getParameter("username"));
        u.setPassword(req.getParameter("password"));
        u.setRole(req.getParameter("role"));

        // Tùy bạn có update hay không. Nếu chưa có, tạm thời chuyển về list.
        resp.sendRedirect(req.getContextPath() + "/user/list?edited=1");
    }
}
