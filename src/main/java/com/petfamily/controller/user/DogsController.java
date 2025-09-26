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

public class DogsController {
    @Autowired
    private PetService petService;

    @GetMapping("dogs")
    public String dogs(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "12") int size,
                       Model model) {
        int typeId = 1; // loại sản phẩm "dog"
        Page<Pet> petsPage = petService.getPetsByTypeIdPaginated(typeId, page, size);

        model.addAttribute("dogsList", petsPage);
        model.addAttribute("currentDogPage", page);
        model.addAttribute("totalDogPages", petsPage.getTotalPages());

        return "pets/user/dogs";
    }
}
