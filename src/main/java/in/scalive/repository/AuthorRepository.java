package in.scalive.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.entity.Author;
public interface AuthorRepository extends JpaRepository<Author, Long> {
 
 Author findByEmail(String email);
boolean existsByEmail(String email);
}
