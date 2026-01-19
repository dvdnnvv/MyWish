package com.dasha.mywish.filter;

import com.dasha.mywish.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("AuthenticationFilter инициализирован");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = httpRequest.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            System.out.println("Пользователь " + user.getUsername() + " доступ разрешен: " + path);
            chain.doFilter(request, response);
        } else {
            System.out.println("Доступ запрещен для пути: " + path);
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/auth");
        }
    }

    private boolean isPublicPath(String path) {

        return path.startsWith("/auth") ||
                path.startsWith("/register") ||
                path.startsWith("/public/") ||
                path.startsWith("/css/") ||
                path.startsWith("/js/") ||
                path.equals("/");
    }


    @Override
    public void destroy() {
        System.out.println("AuthenticationFilter уничтожен");
    }
}