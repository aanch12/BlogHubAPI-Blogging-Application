package in.scalive.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.dto.AuthResponseDTO;
import in.scalive.dto.LoginRequestDTO;
import in.scalive.dto.RegisterRequestDTO;
import in.scalive.entity.Author;
import in.scalive.exception.ResourceAlreadyExistException;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.AuthorRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
@Service
public class AuthService {

	private AuthorRepository authRepo;
    
	@Autowired
	public AuthService(AuthorRepository authRepo) {
		this.authRepo = authRepo;
	}
	
	public AuthResponseDTO register(RegisterRequestDTO req) {
		
		//check if email already exist
		if(authRepo.existsByEmail(req.getEmail())) {
			throw new ResourceAlreadyExistException("Email already registered");
		}
		
		//convert DTO into entity
		Author author = new Author();
		author.setName(req.getName());
		author.setEmail(req.getEmail());
		author.setPassword(req.getPassword());
		author.setAbout(req.getAbout());
		author.setRole("USER");
		
		//save the entity
		 Author savedAuthor = authRepo.save(author);
		 
		 return (new AuthResponseDTO(savedAuthor.getId(),
				 savedAuthor.getName(),
				 savedAuthor.getEmail(),
				 savedAuthor.getRole(),
				 "Registration Successful"));
	}
	public AuthResponseDTO login(LoginRequestDTO req, HttpSession session) {
		//check if email already exist
		Author author = authRepo.findByEmail(req.getEmail());
				if(author == null) {
					throw new ResourceNotFoundException("Invalid UserId or Password");
				}
				if(!author.getPassword().equals(req.getPassword())) {
					throw new ResourceNotFoundException("Invalid UserId or Password");
				}
				session.setAttribute("userId", author.getId());
				session.setAttribute("userRole", author.getRole());
				session.setAttribute("userName", author.getName());
				session.setAttribute("userEmail", author.getEmail());
				return (new AuthResponseDTO(author.getId(),
						 author.getName(),
						 author.getEmail(),
						 author.getRole(),
						 "Login Successful"));
	}
	
	public void logout(HttpSession session) {
		session.invalidate();
	}
	
	public AuthResponseDTO getCurrentUser(HttpSession session) {
	Long userId =(Long) session.getAttribute("userId");
	if(userId == null) {
		throw new ResourceNotFoundException("No user logged in");
	}
	String userName = (String)session.getAttribute("userName");
	String userEmail = (String)session.getAttribute("userEmail");
	String userRole = (String)session.getAttribute("userRole");
	return new AuthResponseDTO(userId, userName,userEmail,userRole,"Current User Data");
	}

	
}
