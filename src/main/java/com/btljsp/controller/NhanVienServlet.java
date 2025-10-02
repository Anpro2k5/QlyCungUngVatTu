package com.btljsp.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet; // javax.*
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.NhanVienDAO;

@WebServlet(name = "NhanVienServlet", urlPatterns = {
        "/nhanvien/add", "/nhanvien/edit", "/nhanvien/delete"
})
public class NhanVienServlet extends HttpServlet {
    private NhanVienDAO dao;

    @Override
    public void init() {
        dao = new NhanVienDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath(); // /nhanvien/add|edit|delete
        switch (path) {
            case "/nhanvien/add":
                // hiển thị form thêm
                req.getRequestDispatcher("/WEB-INF/views/nhanvien-form.jsp").forward(req, resp);
                break;
            case "/nhanvien/edit":
                // load dữ liệu lên form sửa, ví dụ ?id=...
                // NhanVien nv = dao.findById(Integer.parseInt(req.getParameter("id")));
                // req.setAttribute("nv", nv);
                req.getRequestDispatcher("/WEB-INF/views/nhanvien-form.jsp").forward(req, resp);
                break;
            case "/nhanvien/delete":
                // dao.delete(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/nhanvien/list");
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getServletPath();
        if ("/nhanvien/add".equals(path)) {
            // đọc param, dao.insert(...)
            resp.sendRedirect(req.getContextPath() + "/nhanvien/list");
        } else if ("/nhanvien/edit".equals(path)) {
            // đọc param, dao.update(...)
            resp.sendRedirect(req.getContextPath() + "/nhanvien/list");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
