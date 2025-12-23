package com.hirecv.auth.service;

import com.hirecv.auth.dto.request.EmployeeRegistrationRequest;
import com.hirecv.auth.dto.response.EmployeeResponse;
import com.hirecv.auth.entity.Client;
import com.hirecv.auth.entity.User;
import com.hirecv.auth.enums.UserRole;
import com.hirecv.auth.repository.ClientRepository;
import com.hirecv.auth.repository.UserRepository;
import com.hirecv.auth.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Transactional
    public EmployeeResponse registerEmployee(EmployeeRegistrationRequest request,
                                             Long clientAdminId,
                                             Long tenantClientId) {
        // Validate email uniqueness
        if (userRepository.existsByUserEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Get client
        Client client = clientRepository.findById(tenantClientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        // Create employee
        User employee = new User(
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getFirstName(),
                request.getLastName(),
                UserRole.EMPLOYEE
        );
        employee.setTenantClient(client);
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setCreatedBy(clientAdminId);
        employee.setIsEmailVerified(false); // Use setter matching the updated User entity

        employee = userRepository.save(employee);

        // Build response
        EmployeeResponse response = new EmployeeResponse();
        response.setUserId(employee.getUserId());
        response.setEmail(employee.getUserEmail());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setRole(employee.getUserRole().name());
        response.setPhoneNumber(employee.getPhoneNumber());
        response.setIsActive(employee.getIsActive()); // updated getter
        response.setIsEmailVerified(employee.getIsEmailVerified()); // updated getter
        response.setTenantClientId(client.getClientId());
        response.setTenantClientName(client.getClientName());
        response.setCreatedAt(employee.getCreatedAt());

        return response;
    }
}
