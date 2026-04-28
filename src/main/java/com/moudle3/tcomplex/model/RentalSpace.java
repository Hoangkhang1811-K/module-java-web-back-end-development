package com.moudle3.tcomplex.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RentalSpace {
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private String code;
    private double area;
    private String status;
    private int floor;
    private String officeType;
    private String description;
    private BigDecimal rentPrice;
    private LocalDate startDate;
    private LocalDate endDate;

    public RentalSpace() {
    }

    public RentalSpace(String code, double area, String status, int floor, String officeType,
                       String description, BigDecimal rentPrice, LocalDate startDate, LocalDate endDate) {
        this.code = code;
        this.area = area;
        this.status = status;
        this.floor = floor;
        this.officeType = officeType;
        this.description = description;
        this.rentPrice = rentPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getOfficeType() {
        return officeType;
    }

    public void setOfficeType(String officeType) {
        this.officeType = officeType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getRentPrice() {
        return rentPrice;
    }

    public void setRentPrice(BigDecimal rentPrice) {
        this.rentPrice = rentPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStartDateDisplay() {
        return startDate != null ? startDate.format(DISPLAY_DATE_FORMATTER) : "";
    }

    public String getEndDateDisplay() {
        return endDate != null ? endDate.format(DISPLAY_DATE_FORMATTER) : "";
    }
}
