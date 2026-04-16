package com.example.session9miniprj.validator;

import com.example.session9miniprj.dto.BookingDTO;
import com.example.session9miniprj.model.Resource;
import com.example.session9miniprj.reponsitory.ResourceDao;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StockQuantityValidator implements ConstraintValidator<StockQuantity, BookingDTO> {
    @Override
    public boolean isValid(BookingDTO dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        Integer quantity = dto.getQuantity();
        Integer resourceId = dto.getResourceId();

        if (quantity == null || resourceId == null) return true;

        // tìm resource
        Resource resource = ResourceDao.resourceList.stream()
                .filter(r -> r.getId().equals(resourceId))
                .findFirst()
                .orElse(null);

        if (resource == null) return true;

        boolean isValid = quantity <= resource.getQuantity();

        if (!isValid) {
            // gắn lỗi vào field quantity
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    "Số lượng vượt quá tồn kho (" + resource.getQuantity() + ")"
            ).addPropertyNode("quantity").addConstraintViolation();
        }

        return isValid;
    }
}
