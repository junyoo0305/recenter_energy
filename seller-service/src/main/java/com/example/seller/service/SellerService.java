package com.example.seller.service;

import com.example.seller.model.SellerSignUp;
import com.example.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SellerService {

    private final SellerRepository sellerRepository;

    // 상세 조회
    public Optional<SellerSignUp> getSellerById(Long id) {
        return sellerRepository.findById(id);
    }

    // [핵심] 승인 상태 변경 (Y <-> N)
    @Transactional
    public void updateApproval(Long id, String status) {
        SellerSignUp seller = sellerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 회원이 존재하지 않습니다."));

        seller.setApprovalYn(status); // 'Y' or 'N' 저장

        // (선택사항) 여기서 이메일 발송 로직을 추가할 수 있습니다.
        // if("Y".equals(status)) { emailService.sendApprovalMail(...); }
    }
}