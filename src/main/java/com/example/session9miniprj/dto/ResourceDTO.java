package com.example.session9miniprj.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResourceDTO {
    @NotNull(message = "Id không được để trống")
    @Min(value = 1, message = "Id phải > 0")
    private Integer id;
    @NotBlank(message = "name resource khong duoc de trong")
    private String name;
    private String image;
    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Integer quantity;

    public ResourceDTO() {
    }

    public ResourceDTO(String name, Integer id, String image, Integer quantity) {
        this.name = name;
        this.id = id;
        this.image = image;
        this.quantity = quantity;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
