package com.example.Capstone1.Service;

import com.example.Capstone1.Modle.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service

public class CategoryService {
    ArrayList<Category> categorys = new ArrayList<>();

    public ArrayList<Category> getCategory() {
        return categorys;
    }

    public void addCategory(Category category) {
        categorys.add(category);
    }

    public boolean deleteCategory(String id) {
        for (Category category : categorys) {
            if (category.getId().equalsIgnoreCase(id)) {
                categorys.remove(category);
                return true;
            }
        }
        return false;
    }

    public boolean updateCategory(String id, Category category) {
        for (int i = 0; i < categorys.size(); i++) {
            if (categorys.get(i).getId().equalsIgnoreCase(id)) {
                categorys.set(i, category);
                return true;
            }
        }
        return false;

    }

}
