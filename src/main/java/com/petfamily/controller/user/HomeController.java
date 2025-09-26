package com.petfamily.controller.user;

import com.petfamily.models.Pet;
import com.petfamily.services.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping(value = "pets")
public class HomeController {
    @Autowired
    private PetService petService;

    @GetMapping("home")
    public String home(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "8") int size,
                          Model model) {

        List<Pet> latestPets = petService.getLatestPets();
        model.addAttribute("latestPets", latestPets);

        int catTypeId = 2; // loại sản phẩm "cat"
        Page<Pet> catsPage = petService.getPetsByTypeIdPaginated(catTypeId, page, size);
        model.addAttribute("catsList", catsPage);

        int dogTypeId = 1; // loại sản phẩm "dog"
        Page<Pet> dogsPage = petService.getPetsByTypeIdPaginated(dogTypeId, page, size);

        model.addAttribute("dogsList", dogsPage);

        return "pets/home";
    }

    @GetMapping("/infor/{id}")
    public String viewPetDetail(@PathVariable Integer id, Model model) {
        Pet petInfor = petService.getPetById(id);
        model.addAttribute("petInfor", petInfor);
        return "pets/user/infor";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "keyword", required = false) String keyword,
                         @RequestParam(defaultValue = "0") int page,
                         @RequestParam(defaultValue = "8") int size,
                         Model model) {
        Page<Pet> petsPage = petService.searchPaginated(keyword, page, size);

        model.addAttribute("petsList", petsPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", petsPage.getTotalPages());

        model.addAttribute("keyword", keyword);

        model.addAttribute("noResults", petsPage.isEmpty());

        return "pets/product";
    }
}
