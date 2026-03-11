package br.com.rian.ecommerce.controller.site;

import br.com.rian.ecommerce.dto.site.SiteConfigDTO;
import br.com.rian.ecommerce.service.site.SiteConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/site")
@RequiredArgsConstructor
public class SiteConfigController {

    private final SiteConfigService service;

    @GetMapping
    public SiteConfigDTO getConfig(){
        return service.getConfig();
    }

    @PutMapping
    public SiteConfigDTO updateConfig(
            @RequestBody SiteConfigDTO dto
    ){
        return service.save(dto);
    }
}