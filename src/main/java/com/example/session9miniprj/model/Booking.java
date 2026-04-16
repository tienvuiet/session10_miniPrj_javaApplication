package com.example.session9miniprj.model;

import java.time.LocalDate;

public class Booking {
    private Integer id;
    private Student student;
    private Resource resource;
    private Integer quantity;
    private LocalDate borrowDate; //ngay nhan thiet bi
    private LocalDate returnDate; //ngay tra thiet bi
    private String reason;
    private Boolean status;

    public Booking() {
    }

    public Booking(Integer id, Student student, Resource resource, Integer quantity, LocalDate borrowDate, LocalDate returnDate, String reason, Boolean status) {
        this.id = id;
        this.student = student;
        this.resource = resource;
        this.quantity = quantity;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.reason = reason;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
