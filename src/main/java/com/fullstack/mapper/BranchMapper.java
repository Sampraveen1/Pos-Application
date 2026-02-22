package com.fullstack.mapper;

import com.fullstack.model.Branch;
import com.fullstack.model.Store;
import com.fullstack.payload.dto.BranchDto;

public class BranchMapper {

    public static BranchDto toDto(Branch branch){
        return BranchDto.builder()
                .id(branch.getId())
                .branchName(branch.getBranchName())
                .address(branch.getAddress())
                .phone(branch.getPhone())
                .email(branch.getEmail())
                .closeTime(branch.getCloseTime())
                .openTime(branch.getOpenTime())
                .workingDays(branch.getWorkingDays())
                .storeId(branch.getStore()!=null?branch.getStore().getId():null)
                .createAt(branch.getCreateAt())
                .updateAt(branch.getUpdateAt())
                .build();
    }


    public static Branch toEntity(BranchDto branchDto, Store store){
              return Branch.builder()
                      .branchName(branchDto.getBranchName())
                      .address(branchDto.getAddress())
                      .store(store)
                      .email(branchDto.getEmail())
                      .phone(branchDto.getPhone())
                      .closeTime(branchDto.getCloseTime())
                      .openTime(branchDto.getOpenTime())
                      .workingDays(branchDto.getWorkingDays())
                      .createAt(branchDto.getCreateAt())
                      .updateAt(branchDto.getUpdateAt())
                      .build();
    }
}
