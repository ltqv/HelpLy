<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="Trang chủ"/>
</jsp:include>

<div class="container mt-4">
    <h2 class="mb-4"><i class="fas fa-fire"></i> Video HOT</h2>
    
    <!-- Video Grid -->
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
                            <c:choose>
                                <c:when test="${not empty sessionScope.user}">
                                    <form action="${pageContext.request.contextPath}/favorite" method="post" class="d-inline">
                                        <input type="hidden" name="videoId" value="${video.id}">
                                        <input type="hidden" name="action" value="like">
                                        <button type="submit" class="btn btn-danger btn-sm">
                                            <i class="fas fa-heart"></i> Like
                                        </button>
                                    </form>
                                    <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-primary btn-sm">
                                        <i class="fas fa-share"></i> Share
                                    </a>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/login" class="btn btn-danger btn-sm">
                                        <i class="fas fa-heart"></i> Like
                                    </a>
                                    <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-sm">
                                        <i class="fas fa-share"></i> Share
                                    </a>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
    
    <!-- Pagination -->
    <nav aria-label="Page navigation" class="mt-5">
        <ul class="pagination justify-content-center">
            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                <a class="page-link" href="?page=1">
                    <i class="fas fa-angle-double-left"></i>
                </a>
            </li>
            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                <a class="page-link" href="?page=${currentPage - 1}">
                    <i class="fas fa-angle-left"></i>
                </a>
            </li>
            
            <c:forEach begin="1" end="${totalPages}" var="i">
                <li class="page-item ${currentPage == i ? 'active' : ''}">
                    <a class="page-link" href="?page=${i}">${i}</a>
                </li>
            </c:forEach>
            
            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                <a class="page-link" href="?page=${currentPage + 1}">
                    <i class="fas fa-angle-right"></i>
                </a>
            </li>
            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                <a class="page-link" href="?page=${totalPages}">
                    <i class="fas fa-angle-double-right"></i>
                </a>
            </li>
        </ul>
    </nav>
</div>

<jsp:include page="../layout/footer.jsp"/>
