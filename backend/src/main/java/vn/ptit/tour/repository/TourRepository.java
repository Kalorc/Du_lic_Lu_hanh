package vn.ptit.tour.repository;
// Trịnh Xuân Thắng phụ trách. Truy cập dữ liệu lưu trữ phục vụ các luồng nghiệp vụ.

import org.springframework.data.jpa.repository.JpaRepository;
import vn.ptit.tour.entity.Tour;

public interface TourRepository extends JpaRepository<Tour, Long> {
}
