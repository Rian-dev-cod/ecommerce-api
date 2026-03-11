package br.com.rian.ecommerce.service.category;

import br.com.rian.ecommerce.dto.category.CategoryDTO;
import br.com.rian.ecommerce.model.category.Category;
import br.com.rian.ecommerce.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;


    public CategoryDTO create(CategoryDTO dto){

        Category category = Category.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();

        return toDTO(repository.save(category));
    }

    public List<CategoryDTO> findAll(){

        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    public CategoryDTO findById(Long id){

        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        return toDTO(category);
    }


    public CategoryDTO update(Long id, CategoryDTO dto){

        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        return toDTO(repository.save(category));
    }

    public void delete(Long id){

        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        repository.delete(category);
    }


    private CategoryDTO toDTO(Category category){

        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .createdBy(category.getCreatedBy())
                .updatedBy(category.getUpdatedBy())
                .build();
    }
}