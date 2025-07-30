package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.models.Category;
import org.example.evaluations.evaluation.models.Image;
import org.example.evaluations.evaluation.models.Product;
import org.example.evaluations.evaluation.models.SubCategory;
import org.example.evaluations.evaluation.repos.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    public List<String> getNamesOfAllCategoriesAndLinkedProductsAndTheirImages() {
        List<Category> list = categoryRepo.findAll();
        List<String> res = new ArrayList<>();
        for (Category c : list) {
            for (Product p : c.getProductList()) {
                for (Image i : p.getImages()) {
                    res.add(i.getDescriptiveName());
                }
            }
        }

        return res;
    }

    public List<String> getNamesOfAllCategoriesAndTheirSubCategories() {
        List<Category> list = categoryRepo.findAll();
        List<String> res = new ArrayList<>();
        for (Category c : list) {
            for (SubCategory s : c.getSubCategories()) {
                res.add(s.getName());
            }
        }
        return res;
    }
}
