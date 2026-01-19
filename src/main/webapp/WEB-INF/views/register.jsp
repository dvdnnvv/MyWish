<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Регистрация" scope="request"/>
<jsp:include page="header.jsp"/>

<div class="container">
    <h2>Регистрация</h2>

    <jsp:include page="messages.jsp"/>

    <form action="${pageContext.request.contextPath}/register" method="post" onsubmit="return validatePassword()">
        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" value="${email}" required>
        </div>

        <div class="form-group">
            <label for="username">Имя пользователя:</label>
            <input type="text" id="username" name="username" value="${username}" required>
        </div>

        <div class="form-group">
            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required minlength="6">
        </div>

        <button type="submit" class="btn">Зарегистрироваться</button>
    </form>

    <div class="auth-link">
        Уже есть аккаунт? <a href="${pageContext.request.contextPath}/auth">Войти</a>
    </div>
</div>

<jsp:include page="footer.jsp"/>