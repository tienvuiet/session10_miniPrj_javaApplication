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

@Controller
@RequestMapping("/resources")
public class ResourcesController {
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
          @Valid @ModelAttribute(name = "resourcesDTO") ResourceDTO resourceDTO,
          BindingResult result,
          Model model
    ){
        if(result.hasErrors()){
            // gui lai du lieu cu khi bi loi
           model.addAttribute("resourcesDTO", resourceDTO);
           return "form-create-resources";
        }
        Resource newResource = new Resource(
                resourceDTO.getId(),
                resourceDTO.getName(),
                resourceDTO.getImage(),
                resourceDTO.getQuantity()
        );
        ResourceDao.resourceList.add(newResource);
        return "redirect:/resources";
    }
}
