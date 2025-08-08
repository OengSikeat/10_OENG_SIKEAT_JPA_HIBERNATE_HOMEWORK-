package org.example.product.model.dto.share.resource;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Setter
@Getter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResponse {
    private Integer currentPage;
    private Integer pageSize;
    private Integer totalPages;
    private Integer totalElement;

    public PaginationResponse(Integer page, Integer size, Integer totalElement) {
        int totalPage = (totalElement / size) + (totalElement % size > 0 ? 1 : 0);

        this.currentPage = page;
        this.pageSize = size;
        this.totalPages = totalPage;
        this.totalElement = totalElement;
    }
}
