<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Вход" scope="request"/>
<jsp:include page="header.jsp"/>

<div class="container">
    <h2>Вход в систему</h2>

    <jsp:include page="messages.jsp"/>

    <form action="${pageContext.request.contextPath}/auth/login" method="post">
        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" value="${email}" required>
        </div>

        <div class="form-group">
            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required>
        </div>

        <button type="submit" class="btn">Войти</button>
    </form>

    <div class="auth-link">
        Нет аккаунта? <a href="${pageContext.request.contextPath}/register">Зарегистрироваться</a>
    </div>
</div>

<jsp:include page="footer.jsp"/>