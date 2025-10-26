package com.elkabani.firstspringboot.repositories;

import com.elkabani.firstspringboot.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category getCategoryById(Integer id);
}
