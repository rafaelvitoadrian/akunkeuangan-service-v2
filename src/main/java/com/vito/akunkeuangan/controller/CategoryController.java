package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.convert.category.CategoryConverter;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.model.category.Category;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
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
    @Autowired
    private CategoryConverter categoryConverter;
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;

    @GetMapping("/lists")
    public ResponseEntity<Map<String, Object>> getAllCategoryByAkun(@RequestParam("idAkun") Long idAkunKeuangan, Principal principal) {
        List<CategoryPO> records = categoryService.fetchCategoryAkunKeuangan(idAkunKeuangan, principal);
        Category[] data = new Category[records.size()];
        IBeanAssembler assembler = beanAssemblerFactory.newInstance(4);
        for (int i = 0; i < records.size(); i++) {
            data[i] = (Category) assembler.assemble(records.get(i), 0);
        }
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun", idAkunKeuangan);
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/detail")
    public Category getCategoryByIdCategory(@RequestParam("idAkun") Long idAkunKeuangan,
                                           @RequestParam("idC") Long idC, Principal principal) {
        return toModel(categoryService.fetchCategoryAkunKeuanganById(idAkunKeuangan, idC, principal));
    }

    @PostMapping
    public Category createCategory(@RequestBody Category request) {
        return toModel(categoryService.createCategory(categoryConverter.convert(request)));
    }

    @PutMapping
    public Category updateCategory(@RequestBody Category request) {
        return toModel(categoryService.updateCategory(categoryConverter.convert(request)));
    }

    private Category toModel(CategoryPO record) {
        return (Category) beanAssemblerFactory.newInstance(4).assemble(record, 0);
    }
}
