<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>MyWish - ${pageTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css?v=1005">
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</head>
<body>
    <header>
        <nav>
            <div class="logo">
                <h1>MyWish</h1>
            </div>
            <div class="nav-links">
                <c:if test="${not empty user}">
                    <span>Привет, ${user.username}!</span>
                    <a href="${pageContext.request.contextPath}/wishlists">Мои вишлисты</a>
                    <a href="${pageContext.request.contextPath}/reservations">Мои бронирования</a>
                    <a href="${pageContext.request.contextPath}/auth/logout">Выйти</a>
                </c:if>
                <c:if test="${empty user}">
                    <a href="${pageContext.request.contextPath}/auth">Войти</a>
                    <a href="${pageContext.request.contextPath}/register">Регистрация</a>
                </c:if>
            </div>
        </nav>
    </header>
    <main>