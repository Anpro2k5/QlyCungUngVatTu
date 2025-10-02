package com.btljsp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet; // dùng javax với Tomcat 8.5
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.NhanVienDAO;
import com.btljsp.model.NhanVien;

@WebServlet(name = "ListNhanVienServlet", urlPatterns = {"/nhanvien/list"})
public class ListNhanVienServlet extends HttpServlet {
    private NhanVienDAO nhanVienDAO;

    @Override
    public void init() {
        nhanVienDAO = new NhanVienDAO(); // DAO của bạn
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<NhanVien> list = nhanVienDAO.getAll();  // phương thức của bạn
        req.setAttribute("listNhanVien", list);
        req.getRequestDispatcher("/WEB-INF/views/nhanvien-list.jsp").forward(req, resp);
    }
}
