package br.com.rian.ecommerce.service.customer;

import br.com.rian.ecommerce.dto.customer.*;
import br.com.rian.ecommerce.model.customer.Customer;
import br.com.rian.ecommerce.repository.CustomerRepository;
import br.com.rian.ecommerce.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {

        validateAdult(request.getBirthDate());

        String phone = formatPhone(request);
        String address = formatAddress(request);

        Customer customer = Customer.builder()
                .username(request.getUsername())
                .fullName(request.getFullName())
                .cpf(request.getCpf())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .birthDate(request.getBirthDate())
                .phone(phone)
                .address(address)
                .active(true)
                .build();

        customer = customerRepository.save(customer);

        return mapToResponse(customer);
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        String phone = formatPhone(request);
        String address = formatAddress(request);

        customer.setUsername(request.getUsername());
        customer.setFullName(request.getFullName());
        customer.setCpf(request.getCpf());
        customer.setEmail(request.getEmail());
        customer.setBirthDate(request.getBirthDate());
        customer.setPhone(phone);
        customer.setAddress(address);

        customer = customerRepository.save(customer);

        return mapToResponse(customer);
    }

    public CustomerResponseDTO findById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        return mapToResponse(customer);
    }

    public CustomerResponseDTO findByEmail(String email) {

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        return mapToResponse(customer);
    }

    public CustomerResponseDTO findByCpf(String cpf) {

        Customer customer = customerRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        return mapToResponse(customer);
    }

    public List<CustomerResponseDTO> findAll() {

        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void deleteCustomer(Long id) {

        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }

        customerRepository.deleteById(id);
    }

    public void disableCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        customer.setActive(false);
        customerRepository.save(customer);
    }

    public void enableCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        customer.setActive(true);
        customerRepository.save(customer);
    }

    public CustomerLoginResponseDTO login(CustomerLoginDTO request){

        Customer customer = customerRepository
                .findByEmailOrUsername(request.getLogin(), request.getLogin())
                .orElseThrow(() -> new RuntimeException("Email/usuário ou senha inválidos"));

        if(!passwordEncoder.matches(request.getPassword(), customer.getPassword())){
            throw new RuntimeException("Email/usuário ou senha inválidos");
        }

        String token = jwtTokenProvider.createAccessToken(
                customer.getEmail(),
                List.of("ROLE_CUSTOMER")
        ).getAccessToken();

        return CustomerLoginResponseDTO.builder()
                .customerId(customer.getId())
                .username(customer.getUsername())
                .email(customer.getEmail())
                .token(token)
                .build();
    }

    private void validateAdult(LocalDate birthDate) {

        int age = Period.between(birthDate, LocalDate.now()).getYears();

        if (age < 18) {
            throw new RuntimeException("Cliente deve ter pelo menos 18 anos");
        }
    }

    private String formatPhone(CustomerRequestDTO request) {

        if (request.getPhone() == null) {
            throw new RuntimeException("Telefone é obrigatório");
        }

        return request.getPhone().getCountryCode() + " "
                + request.getPhone().getAreaCode() + " "
                + request.getPhone().getNumber();
    }

    private String formatAddress(CustomerRequestDTO request) {

        if (request.getAddress() == null) {
            throw new RuntimeException("Endereço é obrigatório");
        }

        return request.getAddress().getStreet() + ","
                + request.getAddress().getNumber() + ","
                + request.getAddress().getComplement() + ","
                + request.getAddress().getDistrict() + ","
                + request.getAddress().getCity() + ","
                + request.getAddress().getState() + ","
                + request.getAddress().getZipCode() + ","
                + request.getAddress().getCountry();
    }

    private CustomerResponseDTO mapToResponse(Customer customer) {

        PhoneDTO phoneDTO = null;
        AddressDTO addressDTO = null;

        if (customer.getPhone() != null) {

            String[] phoneParts = customer.getPhone().split(" ");

            phoneDTO = new PhoneDTO();
            phoneDTO.setCountryCode(phoneParts[0]);
            phoneDTO.setAreaCode(phoneParts[1]);
            phoneDTO.setNumber(phoneParts[2]);
        }

        if (customer.getAddress() != null) {

            String[] addressParts = customer.getAddress().split(",");

            addressDTO = new AddressDTO();
            addressDTO.setStreet(addressParts[0]);
            addressDTO.setNumber(addressParts[1]);
            addressDTO.setComplement(addressParts[2]);
            addressDTO.setDistrict(addressParts[3]);
            addressDTO.setCity(addressParts[4]);
            addressDTO.setState(addressParts[5]);
            addressDTO.setZipCode(addressParts[6]);
            addressDTO.setCountry(addressParts[7]);
        }

        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .username(customer.getUsername())
                .fullName(customer.getFullName())
                .cpf(customer.getCpf())
                .email(customer.getEmail())
                .birthDate(customer.getBirthDate())
                .phone(phoneDTO)
                .address(addressDTO)
                .active(customer.getActive())
                .createdAt(customer.getCreatedAt())
                .build();
    }
}