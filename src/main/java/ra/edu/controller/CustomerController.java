package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ra.edu.dto.CustomerRequestDTO;
import ra.edu.dto.CustomerResponseDTO;
import ra.edu.service.CustomerService;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public CustomerResponseDTO register(@RequestBody CustomerRequestDTO dto) {
        return customerService.register(dto);
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO getCustomer(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @PostMapping("/login")
    public CustomerResponseDTO login(@RequestBody CustomerRequestDTO dto) {
        return customerService.login(dto.getEmail(), dto.getPassword());
    }

}
