package services;

import models.Category;
import java.util.*;

public class CategoryService {
    private int id;
    Map<Integer, Category> categories;

    public CategoryService() {
        this.id = 1;
        this.categories = new HashMap<>();
    }

    public Category addCategory(String name) {
        Category category = new Category(id++, name);

        categories.put(category.getId(), category);

        return category;
    }
}
