<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="${wishlist.title}" scope="request"/>
<jsp:include page="header.jsp"/>

<div class="container">
    <h2>${wishlist.title}</h2>

    <c:if test="${not empty wishlist.description}">
        <p class="wishlist-description">${wishlist.description}</p>
    </c:if>

    <div class="wishlist-info">
        <span class="public-badge"> Публичный вишлист</span>
    </div>

    <jsp:include page="messages.jsp"/>




    <div class="wishes-section">
        <h3>Желания</h3>

        <c:if test="${empty wishes}">
            <p>В этом вишлисте пока нет желаний.</p>
        </c:if>

        <c:if test="${not empty wishes}">
            <div class="wishes-list">
                <c:forEach items="${wishes}" var="wish">
                    <div class="wish-item">
                        <div class="wish-header">
                            <h4>${wish.name}</h4>
                            <c:if test="${not empty wish.price}">
                                <span class="wish-price">${wish.price} руб.</span>
                            </c:if>
                        </div>

                        <c:if test="${not empty wish.description}">
                            <p class="wish-description">${wish.description}</p>
                        </c:if>

                        <c:if test="${not empty wish.url}">
                            <div class="wish-url">
                                <a href="${wish.url}" target="_blank"> Ссылка на товар</a>
                            </div>
                        </c:if>

                        <div class="wish-details">
                            <c:if test="${not empty wish.priority}">
                                <span class="wish-priority priority-${wish.priority}">
                                    Приоритет:
                                    <c:choose>
                                        <c:when test="${wish.priority == 'high'}">Высокий</c:when>
                                        <c:when test="${wish.priority == 'medium'}">Средний</c:when>
                                        <c:when test="${wish.priority == 'low'}">Низкий</c:when>
                                        <c:otherwise>${wish.priority}</c:otherwise>
                                    </c:choose>
                                </span>
                            </c:if>

                            <c:if test="${not empty wish.commentForGiver}">
                                <div class="wish-comment">
                                    <strong>Комментарий для дарителя:</strong>
                                    ${wish.commentForGiver}
                                </div>
                            </c:if>
                        </div>

                        <div class="wish-actions">
                            <c:choose>
                                <c:when test="${not empty user}">
                                    <c:choose>
                                        <c:when test="${reservedWishIds.contains(Long.valueOf(wish.id))}">
                                            <span class="btn btn-reserved">
                                                 Забронировано
                                            </span>
                                        </c:when>
                                        <c:otherwise>
                                            <form action="${pageContext.request.contextPath}/reservations" method="post" class="reserve-form">
                                                <input type="hidden" name="wishId" value="${wish.id}">
                                                <button type="submit" class="btn btn-success" onclick="return confirmReserve()">
                                                     Подарю!
                                                </button>
                                            </form>
                                        </c:otherwise>
                                    </c:choose>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/auth" class="btn btn-success"> Подарить (войти)</a>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>
    </div>
</div>

<jsp:include page="footer.jsp"/>