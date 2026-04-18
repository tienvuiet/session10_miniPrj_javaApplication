package com.example.session9miniprj.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public class ResourceDTO {
    @NotNull(message = "Id không được để trống")
    @Min(value = 1, message = "Id phải > 0")
    private Integer id;
    @NotBlank(message = "name resource khong duoc de trong")
    private String name;

    private MultipartFile file;
    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Integer quantity;

    public ResourceDTO(Integer id, String name, MultipartFile file, Integer quantity) {
        this.id = id;
        this.name = name;
        this.file = file;
        this.quantity = quantity;
    }

    public ResourceDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
