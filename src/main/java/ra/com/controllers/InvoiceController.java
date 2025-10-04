package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.entity.Invoice;
import ra.com.security.principal.CustomUserDetails;
import ra.com.security.principal.CustomUserDetailsService;
import ra.com.services.IInvoiceService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    private final IInvoiceService invoiceService;

    @PostMapping("/pay/{reservationId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> pay(@PathVariable Long reservationId) {
        invoiceService.payInvoice(reservationId);
        return ResponseEntity.ok()
                .body(
                        ResponseWrapper.builder()
                                .status(HttpStatus.OK)
                                .code(200)
                                .data("Check out  thành công")
                                .build()
                );
    }

    @GetMapping("/history")
    @PreAuthorize("hasAnyAuthority('ROLE_USER')")
    public ResponseEntity<?> getInvoiceHistoryByCustomerId(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(invoiceService.getInvoiceHistoryByCustomerId(customUserDetails.getCustomer()))
                        .build()
        );
    }
}
