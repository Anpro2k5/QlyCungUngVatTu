package com.btljsp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.MatHangDAO;
import com.btljsp.model.MatHang;

@WebServlet("/mat-hang")
public class MatHangServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<MatHang> list = new MatHangDAO().getAll(); // khÃ´ng cÃ²n SQLException
        req.setAttribute("listMatHang", list);
        req.getRequestDispatcher("/WEB-INF/views/matHang.jsp").forward(req, resp);
    }
}
