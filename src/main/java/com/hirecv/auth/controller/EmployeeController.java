package com.hirecv.auth.controller;

import com.hirecv.auth.dto.request.EmployeeRegistrationRequest;
import com.hirecv.auth.dto.response.EmployeeResponse;
import com.hirecv.auth.security.JwtTokenProvider;
import com.hirecv.auth.security.TenantContext;
import com.hirecv.auth.service.EmployeeService;
import com.hirecv.auth.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @PostMapping("/register")
    @PreAuthorize("hasRole('CLIENT_ADMIN')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> registerEmployee(
            @Valid @RequestBody EmployeeRegistrationRequest request,
            @RequestHeader("Authorization") String token) {

        String jwt = token.substring(7);
        Long clientAdminId = tokenProvider.getUserIdFromToken(jwt);
        Long tenantClientId = TenantContext.getTenantId();

        if (tenantClientId == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(ApiResponse.error("Tenant context not found", null));
        }

        EmployeeResponse response = employeeService.registerEmployee(
                request, clientAdminId, tenantClientId
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Employee registered successfully"));
    }
}