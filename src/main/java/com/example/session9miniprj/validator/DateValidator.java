package com.example.session9miniprj.validator;

import com.example.session9miniprj.dto.BookingDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class DateValidator implements ConstraintValidator<ValidDate, BookingDTO> {

    @Override
    public boolean isValid(BookingDTO dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        LocalDate borrowDate = dto.getBorrowDate();
        LocalDate returnDate = dto.getReturnDate();

        if (borrowDate == null || returnDate == null) return true;

        boolean isValid = true;

        context.disableDefaultConstraintViolation();

        // ❌ Ngày mượn phải > hôm nay
        if (!borrowDate.isAfter(LocalDate.now())) {
            context.buildConstraintViolationWithTemplate(
                    "Ngày mượn phải sau ngày hiện tại"
            ).addPropertyNode("borrowDate").addConstraintViolation();
            isValid = false;
        }

        // ❌ Ngày trả phải > ngày mượn
        if (!returnDate.isAfter(borrowDate)) {
            context.buildConstraintViolationWithTemplate(
                    "Ngày trả phải sau ngày mượn"
            ).addPropertyNode("returnDate").addConstraintViolation();
            isValid = false;
        }

        return isValid;
    }
}