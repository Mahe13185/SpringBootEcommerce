package com.ecommerce.SpringBoot_Ecommerce.Controller;

import com.ecommerce.SpringBoot_Ecommerce.Model.Category;
import com.ecommerce.SpringBoot_Ecommerce.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/public/categories")
//    @RequestMapping(value = "/public/categories",method = RequestMethod.GET)
    public ResponseEntity<List<Category>> getAllCategories(){
        List<Category> allCategories = categoryService.getAllCategories();
//        return allCategories;
//        return ResponseEntity.ok(allCategories);
//        return new ResponseEntity<>(allCategories,HttpStatus.OK);
        return ResponseEntity.status(HttpStatus.OK).body(allCategories);
    }


    @PostMapping("/public/categories")
//    @RequestMapping(value = "/api/public/categories", method = RequestMethod.PUT)
    public ResponseEntity<String> createCategory(@RequestBody Category category){
        categoryService.createCategory(category);
//        return new ResponseEntity<>("Category Created Successful",HttpStatus.CREATED);
//        return ResponseEntity.ok("Category created Successfully");
        return ResponseEntity.status(HttpStatus.OK).body("Category Created Successfully" + category.getCategoryId());
    }

    @DeleteMapping("/admin/categories/{categoryId}")
//    @RequestMapping(value = "/admin/categories/{categoryId}", method = RequestMethod.DELETE)
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){
        try {
            String status = categoryService.deleteCategory(categoryId);
//            return new ResponseEntity<>(status, HttpStatus.OK);
//            return ResponseEntity.ok(status);
            return ResponseEntity.status(HttpStatus.OK).body(status);
        }catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }

    @PutMapping("/public/categories/{categoryId}")
//    @RequestMapping(value = "/public/categories/{categoryId}", method = RequestMethod.PUT)
    public ResponseEntity<String> updateCategory(@RequestBody Category category,
                                                 @PathVariable Long categoryId){
        try {
            Category updateCategory = categoryService.updateCategory(category,categoryId);
            return ResponseEntity.status(HttpStatus.OK).body("Category : " + categoryId + "Updated " + updateCategory.getCategoryName());
        }
        catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }

}
