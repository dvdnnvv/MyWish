<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Мои бронирования" scope="request"/>
<jsp:include page="header.jsp"/>

<div class="container">
    <h2>Мои бронирования</h2>

    <jsp:include page="messages.jsp"/>

    <c:if test="${empty reservations}">
        <div class="empty-state">
            <h3>У вас пока нет бронирований</h3>
            <p>Найдите интересные вишлисты друзей и забронируйте подарки!</p>
        </div>
    </c:if>

    <c:if test="${not empty reservations}">
        <div class="reservations-grid">
            <c:forEach items="${reservations}" var="reservation">
                <div class="reservation-card">
                    <c:set var="wish" value="${wishMap[reservation.id]}"/>
                    <c:set var="wishlist" value="${wishlistMap[reservation.id]}"/>
                    <c:set var="wishlistOwner" value="${userMap[reservation.id]}"/>

                    <c:if test="${not empty wish}">
                        <h4>${wish.name}</h4>

                        <c:if test="${not empty wish.description}">
                            <p class="wish-description">${wish.description}</p>
                        </c:if>

                        <div class="reservation-info">
                            <c:if test="${not empty wish.price}">
                                <p><strong>Цена:</strong> ${wish.price} руб.</p>
                            </c:if>

                            <c:if test="${not empty wishlist and not empty wishlistOwner}">
                                <p><strong>Для:</strong> ${wishlistOwner.username}</p>
                                <p><strong>Вишлист:</strong> ${wishlist.title}</p>
                            </c:if>
                        </div>
                    </c:if>

                    <c:if test="${empty wish}">
                        <p>Информация о подарке не найдена (ID: ${reservation.wishId})</p>
                    </c:if>

                    <div class="reservation-actions">
                        <form action="${pageContext.request.contextPath}/reservations/cancel/${reservation.id}" method="post">
                            <button type="submit" class="btn btn-danger" onclick="return confirm('Отменить бронирование?')">
                                Отменить
                            </button>
                        </form>
                    </div>
                </div>
            </c:forEach>
        </div>
    </c:if>
</div>

<jsp:include page="footer.jsp"/>