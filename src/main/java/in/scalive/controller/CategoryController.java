package in.scalive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.dto.CategoryRequestDTO;
import in.scalive.dto.CategoryResponseDTO;
import in.scalive.dto.CategoryUpdateDTO;
import in.scalive.service.CategoryService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
private CategoryService csrv;


@Autowired
public CategoryController(CategoryService csrv) {
	this.csrv = csrv;
}

@PostMapping
public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO request){
	CategoryResponseDTO response = csrv.createCategory(request);
	return new ResponseEntity<>(response, HttpStatus.CREATED);
}
@GetMapping
public ResponseEntity<List<CategoryResponseDTO>> getAllCtaegories(){
	return ResponseEntity.ok(csrv.getAllCategories());
}
@GetMapping("/{id}")
public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Long id){
	return ResponseEntity.ok(csrv.getCategoryById(id));
}
@PutMapping("/{id}")
public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long id, @RequestBody CategoryUpdateDTO upd){
	return ResponseEntity.ok(csrv.updateCategory(id, upd));
}
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteCategory(@PathVariable Long id){
	csrv.deleteCategory(id);
	return ResponseEntity.ok("Categroy Deleted Successfully");
}
}
