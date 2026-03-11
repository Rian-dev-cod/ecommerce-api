package br.com.rian.ecommerce.repository;

import br.com.rian.ecommerce.model.category.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}