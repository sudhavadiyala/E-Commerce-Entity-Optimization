package org.example.evaluations.evaluation.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Image extends BaseModel{
    private String resolution;

    private Long sizeInKb;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private String descriptiveName;
}
