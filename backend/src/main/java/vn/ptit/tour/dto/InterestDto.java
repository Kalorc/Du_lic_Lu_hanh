package vn.ptit.tour.dto;
// Trịnh Xuân Thắng phụ trách. Định nghĩa dữ liệu request/response trao đổi qua API.

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

public record InterestDto(@JsonSerialize(using = ToStringSerializer.class) Long interestId,
                          String code,
                          String name,
                          String description,
                          boolean active,
                          Short displayOrder) {
}
