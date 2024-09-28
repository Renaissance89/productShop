package com.ak.product_review.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Review {

    @Id
    @GeneratedValue
    private Long id;

    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

//    public Review(String description,User user){
//        this.description=description;
//        this.user=user;
//    }

//    @ManyToOne
//    @JoinColumn(name="product_id")
//    private Product product;

}
