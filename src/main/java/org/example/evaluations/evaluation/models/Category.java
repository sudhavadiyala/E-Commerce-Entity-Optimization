package org.example.evaluations.evaluation.models;

import java.util.List;

import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Category extends BaseModel {

    private String title;

    @OneToMany(mappedBy = "category")
    @Fetch(FetchMode.SUBSELECT)
    private List<Product> productList;

    @OneToMany(mappedBy = "category")
    @Fetch(FetchMode.SELECT)
    @BatchSize(size=3)
    private List<SubCategory> subCategories;
}
