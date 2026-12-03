package com.example.demo.controller;

//import ch.qos.logback.core.model.Model;
import com.example.demo.Entity.Brand;
import com.example.demo.service.BrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/brands")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping
    public String list(Model model){
        model.addAttribute("brands", brandService.findAll());
        return "brand/list";
    }

    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("brand",new Brand());
        return "brand/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model){
        model.addAttribute("brand", brandService.findById(id));
        return "brand/form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("brand") Brand brand,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            return "brand/form";
        }
        try{
            brandService.save(brand);
        }catch(IllegalArgumentException ex){
            bindingResult.rejectValue("name","duplicate",ex.getMessage());
            return "brand/form";
        }
        redirectAttributes.addFlashAttribute("message","luu brand thanh cong");
        return"redirect:/brands";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes){
        brandService.deleteById(id);
        redirectAttributes.addFlashAttribute("message","xoa thanh cong");
        return "redirect:/brands";
    }
}
