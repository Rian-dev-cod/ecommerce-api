package br.com.rian.ecommerce.service.site;

import br.com.rian.ecommerce.dto.site.SiteConfigDTO;
import br.com.rian.ecommerce.model.site.SiteConfig;
import br.com.rian.ecommerce.repository.SiteConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SiteConfigService {

    private final SiteConfigRepository repository;

    public SiteConfigDTO getConfig(){

        SiteConfig config = repository.findAll()
                .stream()
                .findFirst()
                .orElseGet(this::createDefaultConfig);

        return toDTO(config);
    }

    public SiteConfigDTO save(SiteConfigDTO dto){

        SiteConfig config = repository.findAll()
                .stream()
                .findFirst()
                .orElse(new SiteConfig());

        config.setSiteName(dto.getSiteName());
        config.setDescription(dto.getDescription());
        config.setLogoUrl(dto.getLogoUrl());
        config.setBannerUrl(dto.getBannerUrl());
        config.setFaviconUrl(dto.getFaviconUrl());
        config.setInstagram(dto.getInstagram());
        config.setFacebook(dto.getFacebook());
        config.setWhatsapp(dto.getWhatsapp());
        config.setPhone(dto.getPhone());
        config.setEmail(dto.getEmail());
        config.setAddress(dto.getAddress());

        config = repository.save(config);

        return toDTO(config);
    }

    private SiteConfig createDefaultConfig(){

        SiteConfig config = SiteConfig.builder()
                .siteName("My Ecommerce")
                .description("Welcome to our store")
                .logoUrl("")
                .bannerUrl("")
                .faviconUrl("")
                .instagram("")
                .facebook("")
                .whatsapp("")
                .phone("")
                .email("")
                .address("")
                .build();

        return repository.save(config);
    }

    private SiteConfigDTO toDTO(SiteConfig config){

        return SiteConfigDTO.builder()
                .id(config.getId())
                .siteName(config.getSiteName())
                .description(config.getDescription())
                .logoUrl(config.getLogoUrl())
                .bannerUrl(config.getBannerUrl())
                .faviconUrl(config.getFaviconUrl())
                .instagram(config.getInstagram())
                .facebook(config.getFacebook())
                .whatsapp(config.getWhatsapp())
                .phone(config.getPhone())
                .email(config.getEmail())
                .address(config.getAddress())
                .build();
    }
}