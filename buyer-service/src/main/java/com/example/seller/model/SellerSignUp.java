package com.example.seller.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class) // insert_date 자동 주입을 위해 필수
@Table(name = "seller_sign_up")
public class SellerSignUp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sell_serial_num")
    private Long sellSerialNum;

    @Column(name = "sell_com_id", nullable = false, length = 50, unique = true)
    private String sellComId;

    @Column(name = "sell_com_pw", nullable = false, length = 200)
    private String sellComPw;

    @Column(name = "sell_com_email", nullable = false, length = 50)
    private String sellComEmail;

    @Column(name = "sell_com_name", nullable = false, length = 100)
    private String sellComName;

    @Column(name = "sell_reg_num", nullable = false, length = 50)
    private String sellRegNum;

    @Column(name = "sell_rep_name", nullable = false, length = 20)
    private String sellRepName;

    @Column(name = "sell_com_adr", nullable = false, length = 200)
    private String sellComAdr;

    @Column(name = "sell_com_num", nullable = false, length = 20)
    private String sellComNum;

    @Column(name = "sell_bm_name", nullable = false, length = 50)
    private String sellBmName;

    @Column(name = "sell_bm_num", nullable = false, length = 20)
    private String sellBmNum;

    @Column(name = "sell_bm_dep", nullable = false, length = 20)
    private String sellBmDep;

    @CreatedDate // INSERT 시 현재 날짜(YYYY-MM-DD) 자동 저장
    @Column(name = "insert_date", nullable = false, updatable = false)
    private LocalDate insertDate; // DB의 DATE 타입과 매핑

    @Column(name = "approval_yn", nullable = false, length = 1)
    private String approvalYn = "N"; // 기본값 'N' (미승인)

    @Column(name = "del_yn", nullable = false, length = 1)
    private String delYn = "N"; // 기본값 'N' (미삭제)

}