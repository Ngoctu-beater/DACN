package com.petfamily.controller.user;

import com.petfamily.models.Pet;
import com.petfamily.services.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value = "pets/user")

public class CatsController {
    @Autowired
    private PetService petService;

    @GetMapping("cats")
    public String cats(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "12") int size,
                       Model model) {

        int typeId = 2; // loại sản phẩm "cat"
        Page<Pet> petsPage = petService.getPetsByTypeIdPaginated(typeId, page, size);

        model.addAttribute("catsList", petsPage);
        model.addAttribute("currentCatPage", page);
        model.addAttribute("totalCatPages", petsPage.getTotalPages());

        return "pets/user/cats";
    }
}
