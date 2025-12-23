package com.hirecv.auth.service;

import com.hirecv.auth.dto.request.ClientOnboardingRequest;
import com.hirecv.auth.dto.response.AuthResponse;
import com.hirecv.auth.dto.response.ClientResponse;
import com.hirecv.auth.entity.Client;
import com.hirecv.auth.entity.User;
import com.hirecv.auth.enums.SubscriptionStatus;
import com.hirecv.auth.enums.UserRole;
import com.hirecv.auth.repository.ClientRepository;
import com.hirecv.auth.repository.UserRepository;
import com.hirecv.auth.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Transactional
    public ClientResponse onboardClient(ClientOnboardingRequest request, Long superAdminId) {
        // Validate uniqueness
        if (clientRepository.existsByClientCode(request.getClientCode())) {
            throw new RuntimeException("Client code already exists");
        }

        if (clientRepository.existsByClientEmail(request.getClientEmail())) {
            throw new RuntimeException("Client email already exists");
        }

        if (userRepository.existsByUserEmail(request.getAdminEmail())) {
            throw new RuntimeException("Admin email already exists");
        }

        // Create client
        Client client = new Client(
                request.getClientName(),
                request.getClientCode(),
                request.getClientEmail()
        );
        client.setClientPhone(request.getClientPhone());
        client.setSubscriptionPlan(request.getSubscriptionPlan());
        client.setSubscriptionStatus(SubscriptionStatus.ACTIVE);
        client.setCreatedBy(superAdminId);

        client = clientRepository.save(client);

        // Create client admin
        User admin = new User(
                request.getAdminEmail(),
                passwordEncoder.encode(request.getAdminPassword()),
                request.getAdminFirstName(),
                request.getAdminLastName(),
                UserRole.CLIENT_ADMIN
        );
        admin.setTenantClient(client);
        admin.setPhoneNumber(request.getAdminPhone());
        admin.setCreatedBy(superAdminId);
        admin.setIsEmailVerified(false);

        admin = userRepository.save(admin);

        // Build response
        ClientResponse response = new ClientResponse();
        response.setClientId(client.getClientId());
        response.setClientName(client.getClientName());
        response.setClientCode(client.getClientCode());
        response.setClientEmail(client.getClientEmail());
        response.setClientPhone(client.getClientPhone());
        response.setSubscriptionStatus(client.getSubscriptionStatus().name());
        response.setSubscriptionPlan(client.getSubscriptionPlan());
        response.setOnboardedDate(client.getOnboardedDate());
        response.setIsActive(client.getIsActive());

        ClientResponse.UserBasicInfo adminInfo = new ClientResponse.UserBasicInfo(
                admin.getUserId(),
                admin.getUserEmail(),
                admin.getFirstName(),
                admin.getLastName()
        );
        response.setClientAdmin(adminInfo);

        return response;
    }
}