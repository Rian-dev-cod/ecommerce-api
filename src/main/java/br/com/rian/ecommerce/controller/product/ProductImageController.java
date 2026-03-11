package br.com.rian.ecommerce.controller.product;

import br.com.rian.ecommerce.dto.product.ProductImageDTO;
import br.com.rian.ecommerce.model.product.Product;
import br.com.rian.ecommerce.model.product.ProductImage;
import br.com.rian.ecommerce.repository.ProductImageRepository;
import br.com.rian.ecommerce.repository.ProductRepository;
import br.com.rian.ecommerce.service.aws.S3Service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductImageController {

    private final S3Service s3Service;
    private final ProductRepository productRepository;
    private final ProductImageRepository imageRepository;

    @PostMapping("/{productId}/images")
    @PreAuthorize("hasAuthority('UPDATE_PRODUCT')")
    public ResponseEntity<List<ProductImageDTO>> uploadImages(
            @PathVariable Long productId,
            @RequestParam("files") List<MultipartFile> files){

        if(files == null || files.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nenhuma imagem enviada"
            );
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Produto não encontrado"
                        )
                );

        List<ProductImageDTO> images = files.stream().map(file -> {

            String url = s3Service.uploadFile(file);

            ProductImage image = ProductImage.builder()
                    .imageUrl(url)
                    .product(product)
                    .build();

            ProductImage saved = imageRepository.save(image);

            return toDTO(saved);

        }).toList();

        return ResponseEntity.ok(images);
    }

    @GetMapping("/{productId}/images")
    @PreAuthorize("hasAuthority('VIEW_PRODUCTS')")
    public ResponseEntity<List<ProductImageDTO>> getProductImages(
            @PathVariable Long productId){

        List<ProductImageDTO> images =
                imageRepository.findByProductId(productId)
                        .stream()
                        .map(this::toDTO)
                        .toList();

        return ResponseEntity.ok(images);
    }

    @PutMapping("/images/{imageId}")
    @PreAuthorize("hasAuthority('UPDATE_PRODUCT')")
    public ResponseEntity<ProductImageDTO> updateImage(
            @PathVariable Long imageId,
            @RequestParam("file") MultipartFile file){

        ProductImage image = imageRepository.findById(imageId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Imagem não encontrada"
                        )
                );

        String key = image.getImageUrl()
                .substring(image.getImageUrl().lastIndexOf("/") + 1);

        String newUrl = s3Service.updateFile(key, file);

        image.setImageUrl(newUrl);

        ProductImage updated = imageRepository.save(image);

        return ResponseEntity.ok(toDTO(updated));
    }

    @DeleteMapping("/images/{imageId}")
    @PreAuthorize("hasAuthority('DELETE_PRODUCT')")
    public ResponseEntity<Void> deleteImage(
            @PathVariable Long imageId){

        ProductImage image = imageRepository.findById(imageId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Imagem não encontrada"
                        )
                );

        String key = image.getImageUrl()
                .substring(image.getImageUrl().lastIndexOf("/") + 1);

        s3Service.deleteFile(key);

        imageRepository.delete(image);

        return ResponseEntity.noContent().build();
    }

    private ProductImageDTO toDTO(ProductImage image){

        return ProductImageDTO.builder()
                .id(image.getId())
                .imageUrl(image.getImageUrl())
                .productId(image.getProduct().getId())
                .build();
    }
}