package com.fullstack.service;

import com.fullstack.exception.UserException;
import com.fullstack.model.User;
import com.fullstack.payload.dto.BranchDto;

import java.util.List;

public interface BranchService {

    BranchDto createBranch(BranchDto branchDto) throws UserException;
    BranchDto updateBranch(Long id,BranchDto branchDto) throws Exception;
    void deleteBranch(Long id) throws Exception;
    List<BranchDto> getAllBranchByStoreId(Long storeId);
    BranchDto getBranchById(Long id) throws Exception;
}
