package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

public record DestinationStopDto(String destinationId, String name, Integer stopOrder, boolean primary) {
}
