package com.example.session9miniprj.model;

import org.springframework.web.multipart.MultipartFile;

public class Resource {
    private Integer id;
    private String name;
    private String file;
    private Integer quantity;

    public Resource() {
    }

    public Resource(Integer id, String name, String file, Integer quantity) {
        this.id = id;
        this.name = name;
        this.file = file;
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

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
