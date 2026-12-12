package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

public record MediaDto(String mediaId, String mediaType, String mediaUrl,
                       String altText, String caption, Integer sortOrder, boolean cover) {
}
