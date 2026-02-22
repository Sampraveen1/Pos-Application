package com.fullstack.payload.dto;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
public class BranchDto {

    private Long id;

    private String branchName;

    private String address;

    private String phone;

    private String email;

    private List<String> workingDays;

    private LocalTime openTime;

    private LocalTime closeTime;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private StoreDto store;

    private Long storeId;

    private UserDto manager;



}
