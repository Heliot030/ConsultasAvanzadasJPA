package com.gestion.eventos.api.service;

import com.gestion.eventos.api.domain.Category;
import com.gestion.eventos.api.exception.ResourceNotFoundException;
import com.gestion.eventos.api.repository.CategoryRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRespository categoryRespository;

    @Override
    public List<Category> findAll() {
        return categoryRespository.findAll();
    }

    @Override
    public Category findById(Long id) {
        return categoryRespository.findById(id)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("EL ID no encontrado" + id)
                );
    }

    @Override
    public Category save(Category category) {
        return categoryRespository.save(category);
    }

    @Override
    public Category update(Long id, Category category) {
        Category existingCategory = categoryRespository.findById(id)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("EL ID no encontrado" + id));
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        return categoryRespository.save(existingCategory);
    }

    @Override
    public void delete(Category category) {
        if (categoryRespository.existsById(category.getId())) {
            throw new ResourceNotFoundException("EL ID no encontrado" + category.getId());
        }
        categoryRespository.delete(category);
    }

    @Override
    public void deleteById(Long id) {
        if (!categoryRespository.existsById(id)) {
            throw new ResourceNotFoundException("Categoría no encontrada con ID: " + id); // EN ESPAÑOL
        }
        categoryRespository.deleteById(id);
    }


}



