package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

import java.util.List;

public record PageResult<T>(List<T> items, Pagination pagination) {
}
