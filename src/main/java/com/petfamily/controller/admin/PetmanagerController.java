package com.petfamily.controller.admin;

import com.petfamily.models.Pet;
import com.petfamily.models.PetType;
import com.petfamily.services.PetService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping(value = "/pets/admin")
public class PetmanagerController {
    @Autowired
    private PetService petService;

    @GetMapping("petmanager")
    public String petmanager(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,
            Model model) {

        Page<Pet> petsPage = petService.getPetsPaginated(page, size);

        model.addAttribute("petsList", petsPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", petsPage.getTotalPages());

        model.addAttribute("newPet", new Pet());
        model.addAttribute("petTypes", petService.getAllPetTypes());

        return "pets/admin/petmanager";
    }

    // Thêm thú cưng
    @PostMapping("add")
    public String addPet(@ModelAttribute("newPet") Pet pet) {
        petService.save(pet);
        return "redirect:/pets/admin/petmanager";
    }

    // Mở trang chỉnh sửa
    @GetMapping("/edit/{id}")
    public ModelAndView editPetForm(@PathVariable("id") int id) {
        ModelAndView mav = new ModelAndView("pets/admin/edit");

        // Lấy thông tin thú cưng theo ID
        Pet editPet = petService.getPetById(id);

        // Lấy loại thú cưng
        List<PetType> petTypes = petService.getAllPetTypes();

        mav.addObject("editPet", editPet);
        mav.addObject("petTypes", petTypes);

        return mav;
    }

    // Submit form chỉnh sửa
    @PostMapping("/update")
    public String editPetSubmit(@ModelAttribute("editPet") Pet pet) {
        petService.update(pet);
        return "redirect:petmanager";
    }

    // Xóa thú cưng
    @DeleteMapping("/delete/{id}")
    public String deletePet(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            petService.deleteById(id);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Xóa thất bại: " + e.getMessage());
        }
        return "redirect:/pets/admin/petmanager";
    }
}
