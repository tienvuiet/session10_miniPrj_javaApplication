package com.example.session9miniprj.dto;

import com.example.session9miniprj.validator.StockQuantity;
import com.example.session9miniprj.validator.ValidDate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
@ValidDate
@StockQuantity
public class BookingDTO {

    @NotNull(message = "ID sinh viên không được để trống")
    private Integer studentId;

    @NotBlank(message = "Tên không được để trống")
    private String studentName;

    @Email(message = "Email không hợp lệ")
    private String email;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Integer quantity;

    @NotNull(message = "Ngày mượn không được để trống")
    private LocalDate borrowDate;

    @NotNull(message = "Ngày trả không được để trống")
    private LocalDate returnDate;

    @NotBlank(message = "Lý do không được để trống")
    private String reason;

    private Integer resourceId;

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Integer getResourceId() {
        return resourceId;
    }

    public void setResourceId(Integer resourceId) {
        this.resourceId = resourceId;
    }
}

