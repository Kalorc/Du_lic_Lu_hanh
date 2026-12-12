package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

public record AssignedInterestDto(String interestId,
                                  String code,
                                  String name,
                                  boolean active,
                                  String assignedByUserId,
                                  String createdAt) {
}
