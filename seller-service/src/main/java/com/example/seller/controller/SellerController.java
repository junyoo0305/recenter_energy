package com.example.seller.controller;

import com.example.seller.model.SellerSignUp;
import com.example.seller.repository.SellerRepository;
import com.example.seller.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sellers")
public class SellerController {

    private final SellerRepository sellerRepository;
    private final SellerService sellerService;

    // 1. 기업회원 목록 조회
    @GetMapping
    public ResponseEntity<List<SellerSignUp>> getSellerList() {
        // 최신순 정렬 등을 원하시면 repository 메소드를 따로 만드셔도 됩니다.
        return ResponseEntity.ok(sellerRepository.findAll());
    }

    // 2. 기업회원 상세 조회
    @GetMapping("/{id}")
    public ResponseEntity<SellerSignUp> getSellerDetail(@PathVariable Long id) {
        return sellerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/approval")
    public ResponseEntity<?> updateApproval(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String status = body.get("approvalYn"); // "Y" 또는 "N"
        sellerService.updateApproval(id, status);
        return ResponseEntity.ok("승인 상태가 변경되었습니다.");
    }
}