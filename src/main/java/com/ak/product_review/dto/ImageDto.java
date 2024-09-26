package com.ak.product_review.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ImageDto {
    private Long id;
    private String fileName;
    private String downloadUrl;
}
