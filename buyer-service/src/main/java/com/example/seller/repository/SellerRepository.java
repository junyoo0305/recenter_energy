package com.example.seller.repository;

import com.example.seller.model.SellerSignUp; // 패키지명 확인하세요
import com.example.seller.model.SellerSignUp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerRepository extends JpaRepository<SellerSignUp, Long> {
}