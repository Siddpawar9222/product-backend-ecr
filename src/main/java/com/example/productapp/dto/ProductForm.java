package com.example.productapp.dto;

import com.example.productapp.entity.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

// Holds what the user types in the HTML form.
// We use a separate class (not the entity) so the page never exposes
// database internals like the id, and so empty fields can stay empty.
public class ProductForm {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    private BigDecimal price;

    // Integer (not int) so an empty field is null, not 0.
    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;

    // Entity -> form (used when the user clicks Edit)
    public static ProductForm from(Product product) {
        ProductForm form = new ProductForm();
        form.setName(product.getName());
        form.setPrice(product.getPrice());
        form.setQuantity(product.getQuantity());
        return form;
    }

    // Form -> entity (used when saving)
    public Product toProduct() {
        return new Product(name.trim(), price, quantity);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
