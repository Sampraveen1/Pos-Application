package com.fullstack.payload.dto;
import com.fullstack.domain.PaymentType;
import com.fullstack.model.Customer;
import com.fullstack.model.OrderItem;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDto {

    private Long id;

    private Double totalAmount;

    private LocalDateTime createAt;

    private BranchDto branch;

    private Long branchId;

    private UserDto cashier;

    private Customer customer;

    private Long customerId;

    private PaymentType paymentType;

    private List<OrderItemDto> items;
}
