package vn.ptit.tour.service;
// Trịnh Xuân Thắng phụ trách. Xử lý nghiệp vụ và điều phối truy cập dữ liệu.

import java.util.List;

/** Dau vao da duoc trim + validate + normalize. */
public record SearchParams(String keyword,
                           String destinationId,
                           Integer durationDays,
                           Long maxBudget,
                           List<String> interestCodes,
                           boolean availableOnly,
                           int page,
                           int size) {
}
