<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="Báo cáo & Thống kê"/>
</jsp:include>

<div class="container-fluid mt-4">
    <h2 class="mb-4">
        <i class="fas fa-chart-bar"></i> Báo cáo & Thống kê
    </h2>
    
    <!-- Tabs -->
    <ul class="nav nav-tabs mb-4" role="tablist">
        <li class="nav-item" role="presentation">
            <a class="nav-link ${reportType == 'favorites' ? 'active' : ''}" 
               href="${pageContext.request.contextPath}/admin/reports?type=favorites">
                <i class="fas fa-heart"></i> Thống kê Favorites
            </a>
        </li>
        <li class="nav-item" role="presentation">
            <a class="nav-link ${reportType == 'favoriteUsers' ? 'active' : ''}" 
               href="${pageContext.request.contextPath}/admin/reports?type=favoriteUsers">
                <i class="fas fa-users"></i> Lọc Users Yêu thích
            </a>
        </li>
        <li class="nav-item" role="presentation">
            <a class="nav-link ${reportType == 'shares' ? 'active' : ''}" 
               href="${pageContext.request.contextPath}/admin/reports?type=shares">
                <i class="fas fa-share"></i> Lọc Users Chia sẻ
            </a>
        </li>
    </ul>
    
    <!-- Tab Content -->
    <div class="tab-content">
        <!-- Favorites Statistics -->
        <c:if test="${reportType == 'favorites'}">
            <div class="card">
                <div class="card-header bg-danger text-white">
                    <h5 class="mb-0">
                        <i class="fas fa-heart"></i> Thống kê số người yêu thích từng video
                    </h5>
                </div>
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-dark table-striped table-hover">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Video ID</th>
                                    <th>Tiêu đề</th>
                                    <th>Số lượt thích</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${favoriteReport}" var="item" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td><code>${item[0]}</code></td>
                                        <td>${item[1]}</td>
                                        <td>
                                            <span class="badge bg-danger" style="font-size: 1.1em;">
                                                <i class="fas fa-heart"></i> ${item[2]}
                                            </span>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/admin/reports?type=favoriteUsers&videoId=${item[0]}" 
                                               class="btn btn-sm btn-info">
                                                <i class="fas fa-eye"></i> Xem Users
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty favoriteReport}">
                                    <tr>
                                        <td colspan="5" class="text-center text-muted">
                                            Chưa có dữ liệu yêu thích
                                        </td>
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </c:if>
        
        <!-- Favorite Users Filter -->
        <c:if test="${reportType == 'favoriteUsers'}">
            <div class="card">
                <div class="card-header bg-info text-white">
                    <h5 class="mb-0">
                        <i class="fas fa-users"></i> Lọc người yêu thích theo video
                    </h5>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/admin/reports" method="get" class="mb-4">
                        <input type="hidden" name="type" value="favoriteUsers">
                        <div class="row">
                            <div class="col-md-10">
                                <select name="videoId" class="form-select" required>
                                    <option value="">-- Chọn video --</option>
                                    <c:forEach items="${videos}" var="v">
                                        <option value="${v.id}" ${selectedVideo.id == v.id ? 'selected' : ''}>
                                            ${v.title}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-2">
                                <button type="submit" class="btn btn-primary w-100">
                                    <i class="fas fa-filter"></i> Lọc
                                </button>
                            </div>
                        </div>
                    </form>
                    
                    <c:if test="${not empty selectedVideo}">
                        <div class="alert alert-info">
                            <strong>Video đang xem:</strong> ${selectedVideo.title}
                        </div>
                        
                        <div class="table-responsive">
                            <table class="table table-dark table-striped">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Username</th>
                                        <th>Họ và tên</th>
                                        <th>Email</th>
                                        <th>Ngày thích</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${favoriteUsers}" var="user" varStatus="status">
                                        <tr>
                                            <td>${status.index + 1}</td>
                                            <td><strong>${user.id}</strong></td>
                                            <td>${user.fullname}</td>
                                            <td><small>${user.email}</small></td>
                                            <td>
                                                <fmt:formatDate value="${user.likeDate}" pattern="dd/MM/yyyy HH:mm"/>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty favoriteUsers}">
                                        <tr>
                                            <td colspan="5" class="text-center text-muted">
                                                Chưa có ai yêu thích video này
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                        
                        <div class="alert alert-success mt-3">
                            <i class="fas fa-info-circle"></i> 
                            Tổng số người yêu thích: <strong>${favoriteUsers.size()}</strong>
                        </div>
                    </c:if>
                </div>
            </div>
        </c:if>
        
        <!-- Shares Filter -->
        <c:if test="${reportType == 'shares'}">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h5 class="mb-0">
                        <i class="fas fa-share"></i> Lọc người gửi & nhận theo video
                    </h5>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/admin/reports" method="get" class="mb-4">
                        <input type="hidden" name="type" value="shares">
                        <div class="row">
                            <div class="col-md-10">
                                <select name="videoId" class="form-select" required>
                                    <option value="">-- Chọn video --</option>
                                    <c:forEach items="${videos}" var="v">
                                        <option value="${v.id}" ${selectedVideo.id == v.id ? 'selected' : ''}>
                                            ${v.title}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-2">
                                <button type="submit" class="btn btn-primary w-100">
                                    <i class="fas fa-filter"></i> Lọc
                                </button>
                            </div>
                        </div>
                    </form>
                    
                    <c:if test="${not empty selectedVideo}">
                        <div class="alert alert-info">
                            <strong>Video đang xem:</strong> ${selectedVideo.title}
                        </div>
                        
                        <div class="table-responsive">
                            <table class="table table-dark table-striped">
                                <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Người gửi</th>
                                        <th>Email người gửi</th>
                                        <th>Email người nhận</th>
                                        <th>Ngày chia sẻ</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${shares}" var="share" varStatus="status">
                                        <tr>
                                            <td>${status.index + 1}</td>
                                            <td>
                                                <strong>${share.user.id}</strong><br>
                                                <small>${share.user.fullname}</small>
                                            </td>
                                            <td><small>${share.user.email}</small></td>
                                            <td>
                                                <code style="white-space: normal;">${share.emails}</code>
                                            </td>
                                            <td>
                                                <fmt:formatDate value="${share.shareDate}" pattern="dd/MM/yyyy HH:mm"/>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty shares}">
                                        <tr>
                                            <td colspan="5" class="text-center text-muted">
                                                Video này chưa được chia sẻ
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                        
                        <div class="alert alert-success mt-3">
                            <i class="fas fa-info-circle"></i> 
                            Tổng số lần chia sẻ: <strong>${shares.size()}</strong>
                        </div>
                    </c:if>
                </div>
            </div>
        </c:if>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>