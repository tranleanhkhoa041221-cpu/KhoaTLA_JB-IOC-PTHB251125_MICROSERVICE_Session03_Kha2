package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import ra.edu.dto.CustomerRequestDTO;
import ra.edu.dto.CustomerResponseDTO;
import ra.edu.entity.Customer;
import ra.edu.exception.BadRequestException;
import ra.edu.exception.ResourceNotFoundException;
import ra.edu.repository.CustomerRepository;


@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CustomerResponseDTO register(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        customer.setFullName(dto.getFullName());
        customer.setEmail(dto.getEmail());
        customer.setPassword(passwordEncoder.encode(dto.getPassword()));


        Customer saved = customerRepository.save(customer);
        return new CustomerResponseDTO(saved.getId(), saved.getFullName(), saved.getEmail());
    }

    public CustomerResponseDTO getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer với ID " + id + " không tồn tại!"));
        return new CustomerResponseDTO(customer.getId(), customer.getFullName(), customer.getEmail());
    }

    public CustomerResponseDTO login(String email, String password) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("email or password incorrect"));

        if (!passwordEncoder.matches(password, customer.getPassword())) {
            throw new BadRequestException("email or password incorrect");
        }

        return new CustomerResponseDTO(customer.getId(), customer.getFullName(), customer.getEmail());
    }
}
