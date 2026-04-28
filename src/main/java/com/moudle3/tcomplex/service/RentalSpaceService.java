package com.moudle3.tcomplex.service;

import com.moudle3.tcomplex.model.RentalSpace;
import com.moudle3.tcomplex.repository.RentalSpaceRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RentalSpaceService {
    private static final List<String> VALID_STATUS = Arrays.asList("Trống", "Hạ tầng", "Đầy đủ");
    private static final List<String> VALID_OFFICE_TYPES = Arrays.asList("Văn phòng chia sẻ", "Văn phòng trọn gói");
    private final RentalSpaceRepository repository = new RentalSpaceRepository();

    public List<RentalSpace> findAll(String officeType, String maxPrice, String floor) {
        return repository.findAll(officeType, maxPrice, floor);
    }

    public List<String> create(RentalSpace rentalSpace) {
        List<String> errors = validate(rentalSpace);
        if (repository.existsByCode(rentalSpace.getCode())) {
            errors.add("Mã mặt bằng vừa thêm đã tồn tại.");
        }
        if (!errors.isEmpty()) {
            return errors;
        }
        repository.save(rentalSpace);
        return errors;
    }

    public RentalSpace findByCode(String code) {
        return repository.findByCode(code);
    }

    public void deleteByCode(String code) {
        repository.deleteByCode(code);
    }

    public List<String> validate(RentalSpace rentalSpace) {
        List<String> errors = new ArrayList<>();
        if (rentalSpace.getCode() == null || !rentalSpace.getCode().matches("^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$")) {
            errors.add("Mã mặt bằng phải đúng định dạng XXX-XX-XX.");
        }
        if (rentalSpace.getArea() <= 20) {
            errors.add("Diện tích phải lớn hơn 20m2.");
        }
        if (!VALID_STATUS.contains(rentalSpace.getStatus())) {
            errors.add("Trạng thái không hợp lệ.");
        }
        if (rentalSpace.getFloor() < 1 || rentalSpace.getFloor() > 15) {
            errors.add("Tầng phải từ 1 đến 15.");
        }
        if (!VALID_OFFICE_TYPES.contains(rentalSpace.getOfficeType())) {
            errors.add("Loại văn phòng không hợp lệ.");
        }
        if (rentalSpace.getRentPrice() == null || rentalSpace.getRentPrice().compareTo(new BigDecimal("1000000")) <= 0) {
            errors.add("Giá cho thuê phải lớn hơn 1.000.000 VNĐ.");
        }
        if (rentalSpace.getStartDate() == null || rentalSpace.getEndDate() == null) {
            errors.add("Ngày bắt đầu và ngày kết thúc là bắt buộc.");
        } else {
            Period period = Period.between(rentalSpace.getStartDate(), rentalSpace.getEndDate());
            if (period.isNegative() || period.isZero() || rentalSpace.getStartDate().plusMonths(6).isAfter(rentalSpace.getEndDate())) {
                errors.add("Ngày bắt đầu phải nhỏ hơn ngày kết thúc ít nhất 6 tháng.");
            }
        }
        return errors;
    }

    public RentalSpace buildRentalSpace(String code, String area, String status, String floor, String officeType,
                                        String description, String rentPrice, String startDate, String endDate) {
        RentalSpace rentalSpace = new RentalSpace();
        rentalSpace.setCode(code != null ? code.trim() : null);
        rentalSpace.setStatus(status);
        rentalSpace.setOfficeType(officeType);
        rentalSpace.setDescription(description != null ? description.trim() : "");

        try {
            rentalSpace.setArea(Double.parseDouble(area));
        } catch (NumberFormatException e) {
            rentalSpace.setArea(0);
        }

        try {
            rentalSpace.setFloor(Integer.parseInt(floor));
        } catch (NumberFormatException e) {
            rentalSpace.setFloor(0);
        }

        try {
            rentalSpace.setRentPrice(new BigDecimal(rentPrice));
        } catch (NumberFormatException e) {
            rentalSpace.setRentPrice(null);
        }

        try {
            rentalSpace.setStartDate(LocalDate.parse(startDate));
        } catch (DateTimeParseException e) {
            rentalSpace.setStartDate(null);
        }

        try {
            rentalSpace.setEndDate(LocalDate.parse(endDate));
        } catch (DateTimeParseException e) {
            rentalSpace.setEndDate(null);
        }

        return rentalSpace;
    }
}
