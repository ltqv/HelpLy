<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>OE Entertainment - ${param.title}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        :root {
            --primary-color: #e50914;
            --dark-bg: #141414;
            --light-bg: #2f2f2f;
        }
        body {
            font-family: 'Arial', sans-serif;
            background-color: var(--dark-bg);
            color: #fff;
        }
        .navbar {
            background-color: #000;
            box-shadow: 0 2px 8px rgba(0,0,0,0.5);
        }
        .navbar-brand {
            color: var(--primary-color) !important;
            font-size: 1.8rem;
            font-weight: bold;
        }
        .nav-link {
            color: #fff !important;
            margin: 0 10px;
            transition: color 0.3s;
        }
        .nav-link:hover {
            color: var(--primary-color) !important;
        }
        .btn-primary {
            background-color: var(--primary-color);
            border: none;
        }
        .btn-primary:hover {
            background-color: #b20710;
        }
        .card {
            background-color: var(--light-bg);
            border: none;
            transition: transform 0.3s;
        }
        .card:hover {
            transform: scale(1.05);
        }
        .card-img-top {
            height: 200px;
            object-fit: cover;
        }
        .alert {
            position: fixed;
            top: 80px;
            right: 20px;
            z-index: 9999;
            min-width: 300px;
        }
    </style>
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark sticky-top">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-video"></i> Online Entertainment
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/">
                            <i class="fas fa-home"></i> Trang chủ
                        </a>
                    </li>
                    <c:if test="${not empty sessionScope.user}">
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/favorite">
                                <i class="fas fa-heart"></i> Yêu thích
                            </a>
                        </li>
                    </c:if>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="accountDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-user"></i> 
                            <c:choose>
                                <c:when test="${not empty sessionScope.user}">
                                    ${sessionScope.user.fullname}
                                </c:when>
                                <c:otherwise>
                                    Tài khoản
                                </c:otherwise>
                            </c:choose>
                        </a>
                        <ul class="dropdown-menu">
                            <c:choose>
                                <c:when test="${not empty sessionScope.user}">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/edit-profile">
                                        <i class="fas fa-user-edit"></i> Sửa hồ sơ
                                    </a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/change-password">
                                        <i class="fas fa-key"></i> Đổi mật khẩu
                                    </a></li>
                                    <c:if test="${sessionScope.user.admin}">
                                        <li><hr class="dropdown-divider"></li>
                                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/videos">
                                            <i class="fas fa-video"></i> Quản lý Video
                                        </a></li>
                                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/users">
                                            <i class="fas fa-users"></i> Quản lý User
                                        </a></li>
                                        <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/reports">
                                            <i class="fas fa-chart-bar"></i> Báo cáo
                                        </a></li>
                                    </c:if>
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">
                                        <i class="fas fa-sign-out-alt"></i> Đăng xuất
                                    </a></li>
                                </c:when>
                                <c:otherwise>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/login">
                                        <i class="fas fa-sign-in-alt"></i> Đăng nhập
                                    </a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/register">
                                        <i class="fas fa-user-plus"></i> Đăng ký
                                    </a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/forgot-password">
                                        <i class="fas fa-question-circle"></i> Quên mật khẩu
                                    </a></li>
                                </c:otherwise>
                            </c:choose>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Alert Messages -->
    <c:if test="${not empty message}">
        <div class="alert alert-${messageType == 'error' ? 'danger' : 'success'} alert-dismissible fade show" role="alert">
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>
    <c:if test="${not empty sessionScope.user && !sessionScope.user.admin}">
    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user/videos">Quản lý Video Của Tôi</a></li>
</c:if>
