<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="Video yêu thích"/>
</jsp:include>

<div class="container mt-4">
    <h2 class="mb-4"><i class="fas fa-heart"></i> Video yêu thích của tôi</h2>
    
    <c:choose>
        <c:when test="${empty videos}">
            <div class="alert alert-info">
                Bạn chưa có video yêu thích nào. 
                <a href="${pageContext.request.contextPath}/" class="alert-link">Khám phá ngay</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="row g-4">
                <c:forEach items="${videos}" var="video">
                    <div class="col-md-4">
                        <div class="card">
                            <a href="${pageContext.request.contextPath}/detail?id=${video.id}">
                                <img src="${video.poster}" class="card-img-top" alt="${video.title}">
                            </a>
                            <div class="card-body">
                                <h5 class="card-title">${video.title}</h5>
                                <p class="card-text text-muted">
                                    <i class="fas fa-eye"></i> ${video.views} lượt xem
                                </p>
                                <div class="d-flex gap-2">
                                    <form action="${pageContext.request.contextPath}/favorite" method="post" class="d-inline">
                                        <input type="hidden" name="videoId" value="${video.id}">
                                        <input type="hidden" name="action" value="unlike">
                                        <button type="submit" class="btn btn-outline-danger btn-sm">
                                            <i class="fas fa-heart-broken"></i> Unlike
                                        </button>
                                    </form>
                                    <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-primary btn-sm">
                                        <i class="fas fa-share"></i> Share
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<jsp:include page="../layout/footer.jsp"/>