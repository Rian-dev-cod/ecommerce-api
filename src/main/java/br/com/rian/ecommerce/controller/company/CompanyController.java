package br.com.rian.ecommerce.controller.company;

import br.com.rian.ecommerce.dto.company.CompanyDTO;
import br.com.rian.ecommerce.service.company.CompanyService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService service;


    @PostMapping
    @PreAuthorize("hasAuthority('CREATE_COMPANY')")
    public ResponseEntity<CompanyDTO> create(@RequestBody CompanyDTO dto){

        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('VIEW_COMPANIES')")
    public ResponseEntity<List<CompanyDTO>> findAll(){

        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_COMPANIES')")
    public ResponseEntity<CompanyDTO> findById(@PathVariable Long id){

        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_COMPANY')")
    public ResponseEntity<CompanyDTO> update(
            @PathVariable Long id,
            @RequestBody CompanyDTO dto){

        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_COMPANY')")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        service.delete(id);

        return ResponseEntity.ok().build();
    }
}