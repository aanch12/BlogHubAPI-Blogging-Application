package in.scalive.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryRequestDTO {

	@NotBlank(message="Category name is required")
	private String catName;
	@NotBlank(message="Description name is required")
	private String description;
	
}
