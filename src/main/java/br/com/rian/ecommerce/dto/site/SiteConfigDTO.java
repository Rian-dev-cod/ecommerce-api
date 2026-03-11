package br.com.rian.ecommerce.dto.site;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SiteConfigDTO {

    private Long id;

    private String siteName;

    private String description;

    private String logoUrl;

    private String bannerUrl;

    private String faviconUrl;

    private String instagram;

    private String facebook;

    private String whatsapp;

    private String phone;

    private String email;

    private String address;

}