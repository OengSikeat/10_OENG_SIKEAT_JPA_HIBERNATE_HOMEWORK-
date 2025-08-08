package org.example.product.model.dto.share.resource;

import lombok.*;
import org.example.product.model.entity.Product;

import java.util.List;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagedResponseListProduct {
    List<Product> items;
    PaginationResponse pagination;
}
