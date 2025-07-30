package org.example.evaluations.evaluation.repos;

import java.util.Optional;

import org.example.evaluations.evaluation.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long>{
    
    @Query("Select c.title from Category c where c.id = ?1")
    // ("Select p.name from Product where p.category.id = ?1")
    // ("Select p.name from Images where p.category.id = ?1")
    @Override
    default Optional<Category> findById(Long id);

    @Query("Select c.title, c.subCategories from Category c where c.id = ?1")
    public void getNamesOfAllCategoriesAndTheirSubCategories(Long Id);


}
