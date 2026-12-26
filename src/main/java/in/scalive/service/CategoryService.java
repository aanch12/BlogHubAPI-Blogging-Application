package in.scalive.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.dto.CategoryRequestDTO;
import in.scalive.dto.CategoryResponseDTO;
import in.scalive.dto.CategoryUpdateDTO;
import in.scalive.entity.Category;
import in.scalive.exception.ResourceAlreadyExistException;
import in.scalive.repository.CategoryRepository;

@Service
public class CategoryService {
private CategoryRepository cRepo;


@Autowired
public CategoryService(CategoryRepository cRepo) {
	this.cRepo = cRepo;
}

public CategoryResponseDTO createCategory(CategoryRequestDTO catReq) {
	if(cRepo.existsByCatName(catReq.getCatName())) {
		throw new ResourceAlreadyExistException("This category name is already present");
	}
	Category category = new Category();
	category.setCatName(catReq.getCatName());
	category.setDescription(catReq.getDescription());
	Category savedCat = cRepo.save(category);
	return new CategoryResponseDTO(savedCat.getId(),savedCat.getCatName(),savedCat.getDescription());
}
public List<CategoryResponseDTO> getAllCategories(){
	List<Category>catList = cRepo.findAll();
	List<CategoryResponseDTO> catRespList = new ArrayList<>();
	

for(Category cat:catList)	{
	catRespList.add( new CategoryResponseDTO(cat.getId(),cat.getCatName(),cat.getDescription()));
}
return catRespList;
}

public CategoryResponseDTO getCategoryById(Long id) {
	Category cat = cRepo.findById(id).orElse(null);
	if(cat == null) {
		throw new ResourceAlreadyExistException("No category present by id"+" "+id);
	}
	return new CategoryResponseDTO(cat.getId(),cat.getCatName(),cat.getDescription());
}
public CategoryResponseDTO updateCategory(Long id, CategoryUpdateDTO dto ) {
	Category cat = cRepo.findById(id).orElse(null);
	if(cat == null) {
		throw new ResourceAlreadyExistException("No category present by id"+" "+id);
	}
	if(dto == null || (dto.getCatName() == null && dto.getDescription() == null)) {
		throw new IllegalArgumentException("Atleast one field must be present");
	}
	if(dto.getCatName() != null) {
		cat.setCatName(dto.getCatName());
		}
	if(dto.getDescription() != null) {
		cat.setDescription(dto.getDescription());
		}
	Category updatedCat = cRepo.save(cat);
	return new CategoryResponseDTO(updatedCat.getId(), updatedCat.getCatName(),updatedCat.getDescription());
}
public void deleteCategory(Long id) {
	Category cat = cRepo.findById(id).orElse(null);
	if(cat == null) {
		throw new ResourceAlreadyExistException("No category present by id"+" "+id);
	}
	cRepo.delete(cat);
}
}
