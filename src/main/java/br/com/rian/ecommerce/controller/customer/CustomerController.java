package br.com.rian.ecommerce.controller.customer;

import br.com.rian.ecommerce.dto.customer.*;
import br.com.rian.ecommerce.service.customer.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> registerCustomer(
            @RequestBody CustomerRequestDTO request) {

        CustomerResponseDTO customer = customerService.createCustomer(request);

        return ResponseEntity.ok(customer);
    }


    @PostMapping("/login")
    public ResponseEntity<CustomerLoginResponseDTO> login(
            @RequestBody CustomerLoginDTO request){

        CustomerLoginResponseDTO response = customerService.login(request);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerRequestDTO request) {

        CustomerResponseDTO customer = customerService.updateCustomer(id, request);

        return ResponseEntity.ok(customer);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> findById(@PathVariable Long id) {

        CustomerResponseDTO customer = customerService.findById(id);

        return ResponseEntity.ok(customer);
    }

    @GetMapping("/email")
    public ResponseEntity<CustomerResponseDTO> findByEmail(
            @RequestParam String email) {

        CustomerResponseDTO customer = customerService.findByEmail(email);

        return ResponseEntity.ok(customer);
    }

    @GetMapping("/cpf")
    public ResponseEntity<CustomerResponseDTO> findByCpf(
            @RequestParam String cpf) {

        CustomerResponseDTO customer = customerService.findByCpf(cpf);

        return ResponseEntity.ok(customer);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> findAll() {

        List<CustomerResponseDTO> customers = customerService.findAll();

        return ResponseEntity.ok(customers);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/disable")
    public ResponseEntity<Void> disableCustomer(@PathVariable Long id) {

        customerService.disableCustomer(id);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/enable")
    public ResponseEntity<Void> enableCustomer(@PathVariable Long id) {

        customerService.enableCustomer(id);

        return ResponseEntity.ok().build();
    }
}