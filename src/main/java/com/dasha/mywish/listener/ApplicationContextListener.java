package com.dasha.mywish.listener;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


@WebListener
public class ApplicationContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        System.out.println("MyWish запускается");

        ServletContext context = servletContextEvent.getServletContext();

        Connection connection = createDatabaseConnection();

        if (connection != null) {
            context.setAttribute("DBConnection", connection);
            System.out.println("Соединение с базой данных установлено и сохранено");
        } else {
            System.out.println("Не удалось подключиться к базе данных");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {
        System.out.println("MyWish останавливается");

        ServletContext context = servletContextEvent.getServletContext();

        Connection connection = (Connection) context.getAttribute("DBConnection");

        if (connection != null) {
            try {
                connection.close();
                System.out.println("Соединение с базой данных закрыто");
            } catch (SQLException e) {
                System.out.println("Ошибка при закрытии соединения: " + e.getMessage());
            }
        }
    }

    private Connection createDatabaseConnection() {
        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/mywish_db";
            String username = "dasha";
            String password = "";

            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Успешно подключилось к базе данных");

            return connection;

        } catch (ClassNotFoundException e) {
            System.out.println("Драйвер PostgreSQL не найден");
            return null;
        } catch (SQLException e) {
            System.out.println("Ошибка подключения к базе: " + e.getMessage());
            return null;
        }
    }
}