package com.Basic.FullSetup.service;

import com.Basic.FullSetup.dto.CategoryDTO;
import com.Basic.FullSetup.entity.Category;
import com.Basic.FullSetup.mapper.CategoryMapper;
import com.Basic.FullSetup.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {

   // @Autowired
    private CategoryRepository categoryRepository;

    //create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);

    }

    // get all category

    // get category by Id

    // delete category
}
