package com.btljsp.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.btljsp.dao.PhieuXuatHangDAO;
import com.btljsp.model.PhieuXuatHang;

@WebServlet("/phieu-xuat") // chá»‰nh URL mapping theo dá»± Ã¡n cá»§a báº¡n náº¿u cáº§n
public class PhieuXuatHangServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PhieuXuatHangDAO dao = new PhieuXuatHangDAO();

        try {
            List<PhieuXuatHang> ds = dao.getAll();          // cÃ³ thá»ƒ nÃ©m SQLException
            request.setAttribute("dsPhieu", ds);
            request.getRequestDispatcher("/WEB-INF/views/phieu-xuat.jsp")
                   .forward(request, response);
        } catch (SQLException e) {
            // CÃ¡ch 1: nÃ©m lÃªn cho container xá»­ lÃ½ (Ä‘Æ¡n giáº£n, gá»n)
            throw new ServletException("Lá»—i láº¥y danh sÃ¡ch phiáº¿u xuáº¥t", e);

            // CÃ¡ch 2 (tuá»³ chá»n): forward sang trang lá»—i cá»§a báº¡n
            // request.setAttribute("error", e.getMessage());
            // request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }

    // Náº¿u sau nÃ y cáº§n POST, váº«n nÃªn try/catch SQLException tÆ°Æ¡ng tá»±
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
