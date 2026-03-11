package br.com.rian.ecommerce.service.company;

import br.com.rian.ecommerce.dto.company.CompanyDTO;
import br.com.rian.ecommerce.model.company.Company;
import br.com.rian.ecommerce.repository.CompanyRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository repository;

    public CompanyDTO create(CompanyDTO dto){

        Company company = Company.builder()
                .name(dto.getName())
                .cnpj(removeNonNumeric(dto.getCnpj()))
                .email(dto.getEmail())
                .phone(removeNonNumeric(dto.getPhone()))
                .address(dto.getAddress())
                .city(dto.getCity())
                .state(dto.getState())
                .zipcode(removeNonNumeric(dto.getZipcode()))
                .logoUrl(dto.getLogoUrl())
                .build();

        return toDTO(repository.save(company));
    }

    public List<CompanyDTO> findAll(){

        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CompanyDTO findById(Long id){

        Company company = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        return toDTO(company);
    }

    public CompanyDTO update(Long id, CompanyDTO dto){

        Company company = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        company.setName(dto.getName());
        company.setCnpj(removeNonNumeric(dto.getCnpj()));
        company.setEmail(dto.getEmail());
        company.setPhone(removeNonNumeric(dto.getPhone()));
        company.setAddress(dto.getAddress());
        company.setCity(dto.getCity());
        company.setState(dto.getState());
        company.setZipcode(removeNonNumeric(dto.getZipcode()));
        company.setLogoUrl(dto.getLogoUrl());

        return toDTO(repository.save(company));
    }

    public void delete(Long id){

        Company company = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        repository.delete(company);
    }

    private CompanyDTO toDTO(Company company){

        return CompanyDTO.builder()
                .id(company.getId())
                .name(company.getName())
                .cnpj(formatCnpj(company.getCnpj()))
                .email(company.getEmail())
                .phone(formatPhone(company.getPhone()))
                .address(company.getAddress())
                .city(company.getCity())
                .state(company.getState())
                .zipcode(formatZipcode(company.getZipcode()))
                .logoUrl(company.getLogoUrl())
                .build();
    }

    private String formatCnpj(String cnpj){

        if(cnpj == null || cnpj.length() != 14) return cnpj;

        return cnpj.replaceFirst(
                "(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})",
                "$1.$2.$3/$4-$5"
        );
    }

    private String formatPhone(String phone){

        if(phone == null) return phone;

        if(phone.length() == 11){

            return phone.replaceFirst(
                    "(\\d{2})(\\d{5})(\\d{4})",
                    "($1) $2-$3"
            );
        }

        if(phone.length() == 10){

            return phone.replaceFirst(
                    "(\\d{2})(\\d{4})(\\d{4})",
                    "($1) $2-$3"
            );
        }

        return phone;
    }

    private String formatZipcode(String zipcode){

        if(zipcode == null || zipcode.length() != 8) return zipcode;

        return zipcode.replaceFirst(
                "(\\d{5})(\\d{3})",
                "$1-$2"
        );
    }

    private String removeNonNumeric(String value){

        if(value == null) return null;

        return value.replaceAll("[^0-9]", "");
    }

}