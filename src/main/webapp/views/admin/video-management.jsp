<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="Quản lý Video"/>
</jsp:include>

<div class="container-fluid mt-4">
    <h2 class="mb-4">
        <i class="fas fa-video"></i> Quản lý Video
    </h2>

    <div class="row">
        <!-- Form Column -->
        <div class="col-md-4">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <h5 class="mb-0">
                        <c:choose>
                            <c:when test="${not empty video}">
                                <i class="fas fa-edit"></i> Cập nhật Video
                            </c:when>
                            <c:otherwise>
                                <i class="fas fa-plus"></i> Thêm Video Mới
                            </c:otherwise>
                        </c:choose>
                    </h5>
                </div>
                <div class="card-body">
                    <!-- Hiển thị warning nếu có (từ servlet) -->
                    <c:if test="${not empty warning}">
                        <div class="alert alert-warning alert-dismissible fade show" role="alert">
                            ${warning}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <!-- Hiển thị message từ servlet -->
                    <c:if test="${not empty message}">
                        <div class="alert alert-${messageType == 'success' ? 'success' : 'danger'} alert-dismissible fade show" role="alert">
                            ${message}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/admin/videos" method="post">
                        <c:choose>
                            <c:when test="${not empty video}">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="oldId" value="${video.id}">  <!-- Để servlet biết ID cũ nếu cần đổi -->
                            </c:when>
                            <c:otherwise>
                                <input type="hidden" name="action" value="create">
                                <input type="hidden" name="active" value="true">  <!-- Đảm bảo active=true khi tạo mới -->
                            </c:otherwise>
                        </c:choose>

                        <div class="mb-3">
                            <label class="form-label">Video ID (YouTube)</label>
                            <input type="text" class="form-control" name="id"
                                   value="${video.id}" ${not empty video ? 'readonly' : ''} required>
                            <c:if test="${not empty video}">
                                <div class="form-text text-warning"></div>
                            </c:if>
                            <small class="text-muted">Ví dụ: dQw4w9WgXcQ</small>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Tiêu đề</label>
                            <input type="text" class="form-control" name="title"
                                   value="${video.title}" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Poster URL</label>
                            <input type="text" class="form-control" name="poster"
                                   value="${video.poster}" required>
                            <small class="text-muted">URL hình ảnh thumbnail</small>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Mô tả</label>
                            <textarea class="form-control" name="description"
                                      rows="4" required>${video.description}</textarea>
                        </div>

                        <c:if test="${not empty video}">
                            <div class="mb-3 form-check">
                                <input type="checkbox" class="form-check-input" name="active" id="active" value="true" ${video.active ? 'checked' : ''} onchange="toggleActive()">
                                <label class="form-check-label" for="active">Active (Hiển thị trên trang chủ)</label>
                                <div class="form-text">Bỏ check để ẩn video khỏi trang chủ (vẫn tồn tại trong hệ thống).</div>
                            </div>
                            <input type="hidden" name="active" id="activeHidden" value="${video.active ? 'true' : 'false'}">
                        </c:if>

                        <div class="d-grid gap-2">
                            <c:choose>
                                <c:when test="${not empty video}">
                                    <button type="submit" class="btn btn-warning">
                                        <i class="fas fa-save"></i> Update
                                    </button>
                                    <button type="button" class="btn btn-danger"
                                            onclick="confirmDelete('${video.id}')">
                                        <i class="fas fa-trash"></i> Delete
                                    </button>
                                </c:when>
                                <c:otherwise>
                                    <button type="submit" class="btn btn-success">
                                        <i class="fas fa-plus"></i> Create
                                    </button>
                                </c:otherwise>
                            </c:choose>
                            <a href="${pageContext.request.contextPath}/admin/videos"
                               class="btn btn-secondary">
                                <i class="fas fa-redo"></i> Reset
                            </a>
                        </div>
                    </form>

                    <!-- Delete Form -->
                    <form id="deleteForm" action="${pageContext.request.contextPath}/admin/videos"
                          method="post" style="display: none;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" id="deleteId">
                    </form>
                </div>
            </div>
        </div>

        <!-- Table Column -->
        <div class="col-md-8">
            <div class="card">
                <div class="card-header bg-dark text-white">
                    <h5 class="mb-0"><i class="fas fa-list"></i> Danh sách Video</h5>
                </div>
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-dark table-striped table-hover">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Poster</th>
                                    <th>Tiêu đề</th>
                                    <th>Views</th>
                                    <th>Active</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${videos}" var="v">
                                    <tr>
                                        <td>${v.id}</td>
                                        <td>
                                            <img src="${v.poster}" style="width: 80px; height: 50px; object-fit: cover;" alt="${v.title}">
                                        </td>
                                        <td>
                                            <div style="max-width: 200px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;">
                                                ${v.title}
                                            </div>
                                        </td>
                                        <td>
                                            <span class="badge bg-info">${v.views}</span>
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${v.active}">
                                                    <span class="badge bg-success">Yes</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="badge bg-secondary">No</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/admin/videos?action=edit&id=${v.id}"
                                               class="btn btn-sm btn-warning me-1">
                                                <i class="fas fa-edit"></i>
                                            </a>
                                            <button type="button" class="btn btn-sm btn-danger"
                                                    onclick="confirmDelete('${v.id}')">
                                                <i class="fas fa-trash"></i>
                                            </button>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- Pagination -->
                    <nav aria-label="Page navigation" class="mt-3">
                        <ul class="pagination justify-content-center">
                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?page=1">|&lt;</a>
                            </li>
                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage - 1}">&lt;&lt;</a>
                            </li>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <c:if test="${i >= currentPage - 2 && i <= currentPage + 2}">
                                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                                        <a class="page-link" href="?page=${i}">${i}</a>
                                    </li>
                                </c:if>
                            </c:forEach>

                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage + 1}">&gt;&gt;</a>
                            </li>
                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${totalPages}">&gt;|</a>
                            </li>
                        </ul>
                    </nav>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
function confirmDelete(id) {
    if (confirm('Bạn có chắc muốn xóa video này? Hành động không thể hoàn tác!')) {
        document.getElementById('deleteId').value = id;
        document.getElementById('deleteForm').submit();
    }
}

function toggleActive() {
    const checkbox = document.getElementById('active');
    const hidden = document.getElementById('activeHidden');
    if (hidden) {
        hidden.value = checkbox.checked ? 'true' : 'false';  // Gửi false khi untick
    }
}
</script>

<jsp:include page="../layout/footer.jsp"/>