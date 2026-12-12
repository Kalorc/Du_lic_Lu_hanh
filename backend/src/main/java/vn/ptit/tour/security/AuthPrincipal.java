package vn.ptit.tour.security;
// Trịnh Xuân Thắng phụ trách. Xử lý danh tính, JWT và ngữ cảnh xác thực của request.

import vn.ptit.tour.entity.Role;

/** Thong tin nguoi dung da xac thuc, gan vao SecurityContext. */
public record AuthPrincipal(Long userId, String username, String fullName, Role role) {
}
