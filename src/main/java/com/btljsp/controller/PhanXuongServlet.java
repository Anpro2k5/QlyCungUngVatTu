package com.btljsp.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;   // <<< import láº¡i utils
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.PhanXuongDAO;
import com.btljsp.model.PhanXuong;
import com.btljsp.utils.DBConnection;

@WebServlet("/phan-xuong")
public class PhanXuongServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<PhanXuong> list;
        try (Connection conn = DBConnection.getConnection()) { // cÃ³ thá»ƒ nÃ©m SQLException
            PhanXuongDAO dao = new PhanXuongDAO(conn);
            list = dao.getAll(); // cÅ©ng cÃ³ thá»ƒ nÃ©m SQLException náº¿u DAO khai bÃ¡o throws
        } catch (SQLException e) {
            throw new ServletException("Lá»—i táº£i danh sÃ¡ch phÃ¢n xÆ°á»Ÿng", e);
        }

        request.setAttribute("list", list);
        request.getRequestDispatcher("/phanxuong.jsp").forward(request, response);
    }
}
