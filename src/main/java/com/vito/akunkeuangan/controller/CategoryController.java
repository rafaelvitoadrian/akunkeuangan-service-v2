package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.service.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/lists")
    public ResponseEntity<Map<String, Object>> getAllCategoryByAkun(@RequestParam("idAkun") Long idAkunKeuangan, Principal principal) {
//        return categoryService.fetchCategoryAkunKeuangan(idAkunKeuangan, principal);
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun",idAkunKeuangan);
        response.put("data", categoryService.fetchCategoryAkunKeuangan(idAkunKeuangan, principal));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/detail")
    public CategoryPO getCategoryByIdCategory(@RequestParam("idAkun") Long idAkunKeuangan,
                                                    @RequestParam("idC") Long idC,Principal principal) {
        return categoryService.fetchCategoryAkunKeuanganById(idAkunKeuangan, idC,principal);
    }

    @PostMapping
    public CategoryPO createCategory(@RequestBody  CategoryPO categoryPO) {
        return categoryService.createCategory(categoryPO);
    }

    @PutMapping
    public CategoryPO updateCategory(@RequestBody  CategoryPO categoryPO) {
        return categoryService.updateCategory(categoryPO);
    }
}
