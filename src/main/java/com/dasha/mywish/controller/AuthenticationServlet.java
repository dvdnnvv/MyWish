package com.dasha.mywish.controller;

import com.dasha.mywish.dao.UserDao;
import com.dasha.mywish.model.User;
import com.dasha.mywish.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/auth/*")
public class AuthenticationServlet extends HttpServlet {
    private UserService userService;
    @Override
    public void init() throws ServletException {
        Connection connection = (Connection) getServletContext().getAttribute("DBConnection");
        UserDao userDao = new UserDao(connection);
        this.userService = new UserService(userDao);
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        String path = request.getPathInfo();
        if (path == null || path.equals("/")) {
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }else if (path.equals("/logout")) {
            logout(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        String path = request.getPathInfo();

        if (path == null || path.equals("/") || path.equals("/login")) {
            login(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");


        if (email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {


            request.setAttribute("error", "Email и пароль обязательны");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        User user = userService.findUserByEmail(email);


        if (user != null && userService.verifyPassword(password, user.getPasswordHash())) {

            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());

            response.sendRedirect(request.getContextPath() + "/wishlists");
        } else {

            request.setAttribute("error", "Неверный email или пароль");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }


        response.sendRedirect(request.getContextPath() + "/auth");
    }
}
