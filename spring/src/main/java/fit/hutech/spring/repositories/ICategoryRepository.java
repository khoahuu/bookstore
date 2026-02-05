package fit.hutech.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fit.hutech.spring.entities.Category;

@Repository
public interface ICategoryRepository extends JpaRepository<Category, Long> {
}