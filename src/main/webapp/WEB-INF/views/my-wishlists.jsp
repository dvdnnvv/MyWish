<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Мои вишлисты" scope="request"/>
<jsp:include page="header.jsp"/>

<div class="container">
    <h2>Мои вишлисты</h2>

    <jsp:include page="messages.jsp"/>


    <div class="create-wishlist">
        <h3>Создать новый вишлист</h3>
        <form action="${pageContext.request.contextPath}/wishlists" method="post" onsubmit="return validateWishlistTitle()">
            <div class="form-group">
                <label for="title">Название вишлиста:</label>
                <input type="text" id="title" name="title" required>
            </div>

            <div class="form-group">
                <label for="description">Описание (необязательно):</label>
                <textarea id="description" name="description" rows="3"></textarea>
            </div>

            <div class="form-group">
                <label>
                    <input type="checkbox" name="isPublic"> Сделать публичным
                </label>
            </div>

            <button type="submit" class="btn">Создать вишлист</button>
        </form>
    </div>


    <div class="wishlists-list">
        <h3>Мои вишлисты</h3>

        <c:if test="${empty wishlists}">
            <p>У вас пока нет вишлистов. Создайте первый!</p>
        </c:if>

        <c:if test="${not empty wishlists}">
            <div class="wishlist-grid">
                <c:forEach items="${wishlists}" var="wishlist">
                    <div class="wishlist-card">
                        <h4>${wishlist.title}</h4>
                        <c:if test="${not empty wishlist.description}">
                            <p>${wishlist.description}</p>
                        </c:if>
                        <div class="wishlist-meta">
                            <span class="visibility">
                                <c:choose>
                                    <c:when test="${wishlist.isPublic}">
                                        Публичный
                                    </c:when>
                                    <c:otherwise>
                                         Приватный
                                    </c:otherwise>
                                </c:choose>
                            </span>
                        </div>
                        <div class="wishlist-actions">
                            <c:if test="${wishlist.isPublic}">
                                <a href="${pageContext.request.contextPath}/public/wishlist/${wishlist.id}"
                                   target="_blank"
                                   class="btn btn-small btn-public">
                                    Публичная ссылка
                                </a>
                            </c:if>

                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>
    </div>


    <div class="add-wish-section">
        <h3>Добавить желание в вишлист</h3>
        <form action="${pageContext.request.contextPath}/wishes" method="post" class="wish-form">
            <div class="form-group">
                <label>Выбери вишлист:</label>
                <select name="wishlistId" required>
                    <c:forEach items="${wishlists}" var="wishlist">
                        <option value="${wishlist.id}">${wishlist.title}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label>Название желания:</label>
                <input type="text" name="name" required>
            </div>

            <div class="form-group">
                <label>Описание (необязательно):</label>
                <textarea name="description" rows="2"></textarea>
            </div>

            <div class="form-group">
                <label>Цена (необязательно):</label>
                <input type="number" name="price" step="0.01">
            </div>

            <button type="submit" class="btn btn-wish">
                Добавить желание
            </button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp"/>