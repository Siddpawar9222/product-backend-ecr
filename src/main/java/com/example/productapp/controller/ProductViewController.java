package com.example.productapp.controller;

import com.example.productapp.dto.ProductForm;
import com.example.productapp.exception.ResourceNotFoundException;
import com.example.productapp.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// @Controller (not @RestController): methods return a template name, not JSON.
// Pages live at /products. The JSON API lives at /api/products.
@Controller
public class ProductViewController {

    private static final String VIEW = "products";           // templates/products.html
    private static final String REDIRECT_LIST = "redirect:/products";

    private final ProductService service;

    public ProductViewController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return REDIRECT_LIST;
    }

    // Show the list + an empty "Add product" form.
    @GetMapping("/products")
    public String list(Model model) {
        model.addAttribute("product", new ProductForm());
        loadPage(model, null);
        return VIEW;
    }

    // Show the list + the form filled with the product being edited.
    @GetMapping("/products/{id}/edit")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("product", ProductForm.from(service.getById(id)));
            loadPage(model, id);
            return VIEW;
        } catch (ResourceNotFoundException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
            return REDIRECT_LIST;
        }
    }

    // CREATE. If validation fails, show the same page again with error messages.
    @PostMapping("/products")
    public String create(@Valid @ModelAttribute("product") ProductForm form,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            loadPage(model, null);
            return VIEW;
        }
        service.create(form.toProduct());
        return REDIRECT_LIST;   // Post-Redirect-Get: refreshing the page won't re-submit the form
    }

    // UPDATE
    @PostMapping("/products/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("product") ProductForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            loadPage(model, id);
            return VIEW;
        }
        try {
            service.update(id, form.toProduct());
        } catch (ResourceNotFoundException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return REDIRECT_LIST;
    }

    // DELETE (HTML forms only support GET and POST, so we use POST)
    @PostMapping("/products/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            service.delete(id);
        } catch (ResourceNotFoundException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return REDIRECT_LIST;
    }

    // Data every render of the page needs.
    private void loadPage(Model model, Long editingId) {
        model.addAttribute("products", service.getAll());
        model.addAttribute("editingId", editingId);   // null = "Add" mode
    }
}
