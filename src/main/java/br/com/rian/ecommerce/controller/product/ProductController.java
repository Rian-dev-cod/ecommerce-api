package br.com.rian.ecommerce.controller.product;

import br.com.rian.ecommerce.dto.product.ProductDTO;
import br.com.rian.ecommerce.service.product.ProductService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;


    @PostMapping
    @PreAuthorize("hasAuthority('CREATE_PRODUCT')")
    public ProductDTO create(@RequestBody ProductDTO dto) {
        return service.create(dto);
    }


    @GetMapping
    public List<ProductDTO> findAll() {
        return service.findAll();
    }


    @GetMapping("/{id}")
    public ProductDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }


    @GetMapping("/search")
    public ProductDTO search(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String name) {

        return service.search(id, code, name);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_PRODUCT')")
    public ProductDTO update(
            @PathVariable Long id,
            @RequestBody ProductDTO dto) {

        return service.update(id, dto);
    }


    @PatchMapping("/{id}/stock")
    @PreAuthorize("hasAuthority('UPDATE_PRODUCT')")
    public ProductDTO updateStock(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        return service.updateStock(id, quantity);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_PRODUCT')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}