package ra.com.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ra.com.model.dto.ResponseWrapper;
import ra.com.model.dto.orderService.OrderServiceDto;
import ra.com.model.entity.OrderService;
import ra.com.services.IOrderServiceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orderServices")
public class OrderServiceController {

    private final IOrderServiceService orderServiceService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<OrderService>> getAll(@RequestParam Long reservationId) {
        return new ResponseEntity<>(
                orderServiceService.getOrderServicesByReservationId(reservationId), HttpStatus.OK);
    }

    @PostMapping("/order")
    @PreAuthorize("hasAnyAuthority('ROLE_USER')")
    public ResponseEntity<?> create(@RequestBody OrderServiceDto orderServiceDto) {
        OrderService orderService = orderServiceService.addOrderService(orderServiceDto);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(orderService)
                        .build()
        );
    }

    @PutMapping("/edit/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> update(@RequestBody OrderServiceDto orderServiceDto, @PathVariable Long id) {
        OrderService orderService = orderServiceService.updateOrderService(orderServiceDto, id);
        return ResponseEntity.ok().body(
                ResponseWrapper.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(orderService)
                        .build()
        );
    }
}
