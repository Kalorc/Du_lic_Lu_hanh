package vn.ptit.tour.security;
// Trịnh Xuân Thắng phụ trách. Xử lý danh tính, JWT và ngữ cảnh xác thực của request.

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class CurrentUser {

    private CurrentUser() {
    }

    public static AuthPrincipal get() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof AuthPrincipal p) {
            return p;
        }
        return null;
    }

    public static Long userId() {
        AuthPrincipal p = get();
        return p == null ? null : p.userId();
    }
}
