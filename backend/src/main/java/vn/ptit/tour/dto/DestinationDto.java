package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

import java.math.BigDecimal;

public record DestinationDto(String destinationId,
                             String name,
                             String slug,
                             String destinationType,
                             String parentDestinationId,
                             String provinceName,
                             String region,
                             String countryCode,
                             BigDecimal latitude,
                             BigDecimal longitude) {
}
