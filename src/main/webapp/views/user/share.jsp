<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="../layout/header.jsp">
    <jsp:param name="title" value="Chia sẻ video"/>
</jsp:include>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-body p-4">
                    <h2 class="text-center mb-4">Chia sẻ video</h2>
                    
                    <div class="mb-4">
                        <h5>${video.title}</h5>
                        <img src="${video.poster}" class="img-fluid mb-2" alt="${video.title}">
                    </div>
                    
                    <form action="${pageContext.request.contextPath}/share" method="post">
                        <input type="hidden" name="videoId" value="${video.id}">
                        
                        <div class="mb-3">
                            <label class="form-label">Email người nhận</label>
                            <textarea class="form-control" name="emails" rows="3" 
                                      placeholder="Nhập email, cách nhau bằng dấu phẩy hoặc chấm phẩy" required></textarea>
                            <small class="text-muted">Ví dụ: email1@gmail.com, email2@gmail.com</small>
                        </div>
                        
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="fas fa-paper-plane"></i> Gửi
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../layout/footer.jsp"/>