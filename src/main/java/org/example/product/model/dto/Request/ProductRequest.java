package org.example.product.model.dto.Request;


import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotBlank(message = "please enter your product name")
    private String name;

    @NotNull(message = "please enter your price")
    @Positive
    @Digits(integer = 5,fraction = 2,message = "quantity cannot exceed 10 thousands")
    private Double price;

    @NotNull(message = "please must enter quantity")
    @PositiveOrZero
    @Digits(integer = 5,fraction = 0, message = "cannot exceed 10 thousands")
    private Integer quantity;
}
