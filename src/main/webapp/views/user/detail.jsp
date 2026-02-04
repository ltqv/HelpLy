<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="${video.title}"/>
</jsp:include>

<div class="container mt-4">
    <div class="row">
        <!-- Video Player -->
        <div class="col-md-8">
            <!-- ✅ PHẦN NÀY ĐÃ SỬA: src động theo video.id -->
            <div class="ratio ratio-16x9 mb-3">
                <iframe
                    src="https://www.youtube.com/embed/${video.id}"
                    title="${video.title}"
                    frameborder="0"
                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                    allowfullscreen>
                </iframe>
            </div>
            
            <h2>${video.title}</h2>
            <p class="text-muted">
                <i class="fas fa-eye"></i> ${video.views} lượt xem
            </p>
            <p>${video.description}</p>
            
            <div class="d-flex gap-2 mt-3">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <form action="${pageContext.request.contextPath}/favorite" method="post" class="d-inline">
                            <input type="hidden" name="videoId" value="${video.id}">
                            <input type="hidden" name="action" value="like">
                            <button type="submit" class="btn btn-danger">
                                <i class="fas fa-heart"></i> Like
                            </button>
                        </form>
                        <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-primary">
                            <i class="fas fa-share"></i> Share
                        </a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-danger">
                            <i class="fas fa-heart"></i> Like
                        </a>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">
                            <i class="fas fa-share"></i> Share
                        </a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
        
        <!-- Viewed Videos Sidebar -->
        <div class="col-md-4">
            <h4>Video đã xem</h4>
            <c:forEach items="${viewedVideos}" var="v">
                <div class="card mb-2">
                    <div class="row g-0">
                        <div class="col-4">
                            <a href="${pageContext.request.contextPath}/detail?id=${v.id}">
                                <img src="${v.poster}" class="img-fluid" style="height: 80px; object-fit: cover;">
                            </a>
                        </div>
                        <div class="col-8">
                            <div class="card-body p-2">
                                <a href="${pageContext.request.contextPath}/detail?id=${v.id}" class="text-dark text-decoration-none">
                                    <h6 class="card-title mb-0">${v.title}</h6>
                                </a>
                                <small class="text-muted">${v.views} views</small>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>