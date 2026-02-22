package com.fullstack.payload.dto;

import com.fullstack.domain.StoreStatus;
import com.fullstack.model.StoreContact;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StoreDto {

    private Long id;

    private String brand;

    private UserDto storeAdmin;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private String description;

    private String storeType;

    private StoreStatus status;

    private StoreContact contact;

}
