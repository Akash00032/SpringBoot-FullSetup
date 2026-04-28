package com.Basic.FullSetup.dto;

import lombok.*;

import java.util.List;

//@Getter
//@Setter
//@ToString


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryDTO {

    private Long id;
    private String name;
    private List<ProductDTO> productList;
}
