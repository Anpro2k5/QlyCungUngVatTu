package com.btljsp.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter("/views/*")

public class BlockViewsDirectFilter implements Filter {
      @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // Nếu là forward từ Servlet thì container sẽ set thuộc tính này
        boolean viaForward = req.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI) != null
                          || req.getAttribute("javax.servlet.forward.request_uri") != null;

        if (!viaForward) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND); // 404 khi gõ thẳng /views/*.jsp
            return;
        }
        chain.doFilter(request, response);
    }  
}
