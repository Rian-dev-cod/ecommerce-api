package br.com.rian.ecommerce.controller.site;

import br.com.rian.ecommerce.service.aws.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/site/media")
@RequiredArgsConstructor
public class SiteMediaController {

    private final S3Service s3Service;

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file){
        return s3Service.uploadFile(file);
    }

}