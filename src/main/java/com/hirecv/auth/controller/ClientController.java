package com.hirecv.auth.controller;

import com.hirecv.auth.dto.request.ClientOnboardingRequest;
import com.hirecv.auth.dto.response.ClientResponse;
import com.hirecv.auth.security.JwtTokenProvider;
import com.hirecv.auth.service.ClientService;
import com.hirecv.auth.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @PostMapping("/onboard")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<ClientResponse>> onboardClient(
            @Valid @RequestBody ClientOnboardingRequest request,
            @RequestHeader("Authorization") String token) {

        String jwt = token.substring(7);
        Long superAdminId = tokenProvider.getUserIdFromToken(jwt);

        ClientResponse response = clientService.onboardClient(request, superAdminId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Client onboarded successfully"));
    }
}