package com.example.session9miniprj.controller;


import com.example.session9miniprj.dto.ResourceDTO;
import com.example.session9miniprj.model.Resource;
import com.example.session9miniprj.reponsitory.ResourceDao;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/resources")
public class ResourcesController {

    String path = "D:\\miniPrj\\session9Miniprj\\src\\main\\webapp\\images";
    @GetMapping
    public String recources(Model model){
        model.addAttribute("resources", ResourceDao.resourceList);
        return "resources";
    }


    @GetMapping("/create")
    public String formCreate(
            Model model
    ){
        model.addAttribute("resourcesDTO", new ResourceDTO());
           return "form-create-resources";
    }

    @PostMapping("/handle-submit")
    public String handleSubmit(
            @Valid @ModelAttribute("resourcesDTO") ResourceDTO resourceDTO,
            BindingResult result,
            Model model
    ) {

        if (result.hasErrors()) {
            return "form-create-resources";
        }

        // lấy tên file
        String fileName = resourceDTO.getFile().getOriginalFilename();
        if (resourceDTO.getFile() == null || resourceDTO.getFile().isEmpty()) {
            result.rejectValue("file", "error.file", "Vui lòng chọn ảnh");
            return "form-create-resources";
        }
        // tạo file
        File convertFile = new File(path + "\\" + fileName);

        try {
            resourceDTO.getFile().transferTo(convertFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        Resource newResource = new Resource(
                resourceDTO.getId(),
                resourceDTO.getName(),
                fileName,
                resourceDTO.getQuantity()
        );

        ResourceDao.resourceList.add(newResource);

        return "redirect:/resources";
    }
}
