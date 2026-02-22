package com.fullstack.controller;

import com.fullstack.payload.dto.BranchDto;
import com.fullstack.payload.response.ApiResponse;
import com.fullstack.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchDto> createBranch(@RequestBody BranchDto branchDto) throws Exception {
      BranchDto createBranch = branchService.createBranch(branchDto);
      return ResponseEntity.ok(createBranch);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchDto> getBranchById(@PathVariable Long id) throws Exception {
        BranchDto createBranch = branchService.getBranchById(id);
        return ResponseEntity.ok(createBranch);
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<BranchDto>> getBranchByStoreId(@PathVariable Long storeId) throws Exception {
        List<BranchDto> createBranch = branchService.getAllBranchByStoreId(storeId);
        return ResponseEntity.ok(createBranch);
    }


    @PutMapping("/{id}")
    public ResponseEntity<BranchDto> updateBranch(@PathVariable Long id, @RequestBody BranchDto branchDto) throws Exception {
        BranchDto updateBranch = branchService.updateBranch(id,branchDto);
        return ResponseEntity.ok(updateBranch);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteBranchById(@PathVariable Long id) throws Exception {
        branchService.deleteBranch(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Branch deleted Successfully");
        return ResponseEntity.ok(apiResponse);
    }
}
