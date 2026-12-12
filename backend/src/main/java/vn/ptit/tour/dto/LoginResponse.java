package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

public record LoginResponse(String accessToken,
                            String tokenType,
                            long expiresInSeconds,
                            String username,
                            String fullName,
                            String role) {
}
