package ra.com.controllers;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.JwtResp;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.dto.customerDto.CustomerDtoLogin;
import ra.com.model.dto.customerDto.CustomerDtoRegister;
import ra.com.model.entity.Customer;
import ra.com.security.jwt.JwtService;
import ra.com.security.principal.CustomUserDetails;
import ra.com.services.ipm.CustomerService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final CustomerService customerService;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody CustomerDtoRegister customerDtoRegister) {
        Customer customer = customerService.register(customerDtoRegister);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(customer)
                        .build()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginCustomer(@RequestBody CustomerDtoLogin customerDtoLogin) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        customerDtoLogin.getEmail(),
                        customerDtoLogin.getPassword()
                )
        );
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails.getUsername());
        JwtResp jwtResp = JwtResp.builder()
                .token(token)
                .customer(userDetails.getCustomer())
                .build();
        log.info("Đăng nhập thành công");
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(jwtResp)
                        .build());

    }

}
