package br.com.rian.ecommerce.service.product;

import br.com.rian.ecommerce.dto.product.ProductDTO;
import br.com.rian.ecommerce.model.category.Category;
import br.com.rian.ecommerce.model.product.Product;
import br.com.rian.ecommerce.repository.CategoryRepository;
import br.com.rian.ecommerce.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductDTO create(ProductDTO dto){

        if(dto.getPrice() == null || dto.getPrice().doubleValue() <= 0){
            throw new RuntimeException("Preço inválido");
        }

        if(dto.getStock() == null || dto.getStock() < 0){
            throw new RuntimeException("Estoque inválido");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        String code = dto.getCode();

        if(code == null || code.isBlank()){
            code = generateProductCode();
        }

        if(repository.existsByCode(code)){
            throw new RuntimeException("Código do produto já existe");
        }

        if(Boolean.TRUE.equals(dto.getPromotion())){
            if(dto.getPromotionalPrice() == null ||
                    dto.getPromotionalPrice().compareTo(dto.getPrice()) >= 0){
                throw new RuntimeException("Preço promocional inválido");
            }
        }

        String user =
                SecurityContextHolder.getContext().getAuthentication().getName();

        Product product = Product.builder()
                .code(code)
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .promotionalPrice(dto.getPromotionalPrice())
                .promotion(dto.getPromotion())
                .featured(dto.getFeatured())
                .stock(dto.getStock())
                .category(category)
                .createdAt(LocalDateTime.now())
                .createdBy(user)
                .build();

        repository.save(product);

        return toDTO(product);
    }

    public List<ProductDTO> findAll(){

        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO findById(Long id){

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        return toDTO(product);
    }

    public ProductDTO update(Long id, ProductDTO dto){

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        if(dto.getPrice() != null && dto.getPrice().doubleValue() <= 0){
            throw new RuntimeException("Preço inválido");
        }

        if(dto.getStock() != null && dto.getStock() < 0){
            throw new RuntimeException("Estoque inválido");
        }

        if(Boolean.TRUE.equals(dto.getPromotion())){
            if(dto.getPromotionalPrice() == null ||
                    dto.getPromotionalPrice().compareTo(dto.getPrice()) >= 0){
                throw new RuntimeException("Preço promocional inválido");
            }
        }

        String user =
                SecurityContextHolder.getContext().getAuthentication().getName();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setPromotion(dto.getPromotion());
        product.setPromotionalPrice(dto.getPromotionalPrice());
        product.setFeatured(dto.getFeatured());
        product.setStock(dto.getStock());
        product.setCategory(category);
        product.setUpdatedAt(LocalDateTime.now());
        product.setUpdatedBy(user);

        repository.save(product);

        return toDTO(product);
    }

    public void delete(Long id){

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        repository.delete(product);
    }

    public ProductDTO updateStock(Long id, Integer quantity){

        if(quantity == null || quantity < 0){
            throw new RuntimeException("Quantidade inválida");
        }

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        product.setStock(quantity);

        repository.save(product);

        return toDTO(product);
    }

    public ProductDTO search(Long id, String code, String name){

        if(id != null){
            return toDTO(repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado")));
        }

        if(code != null){
            return toDTO(repository.findByCode(code)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado")));
        }

        if(name != null){

            List<Product> products = repository.findByNameContainingIgnoreCase(name);

            if(products.isEmpty()){
                throw new RuntimeException("Produto não encontrado");
            }

            return toDTO(products.get(0));
        }

        throw new RuntimeException("Parâmetro de busca inválido");
    }

    private String generateProductCode(){

        return "PRD-" + UUID.randomUUID()
                .toString()
                .substring(0,8)
                .toUpperCase();
    }

    private ProductDTO toDTO(Product product){

        List<String> images = null;

        if(product.getImages() != null){
            images = product.getImages()
                    .stream()
                    .map(i -> i.getImageUrl())
                    .toList();
        }

        return ProductDTO.builder()
                .id(product.getId())
                .code(product.getCode())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .promotionalPrice(product.getPromotionalPrice())
                .promotion(product.getPromotion())
                .featured(product.getFeatured())
                .stock(product.getStock())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .images(images)
                .build();
    }
}