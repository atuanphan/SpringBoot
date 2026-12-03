package com.jonet.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "stg_fis_taichinh")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FisTaiChinhEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ma_giao_dich", length = 50)
    private String ma_giao_dich;

    @Column(name = "ma_don_vi", length = 50)
    private String ma_don_vi;

    @Column(name = "ngay_chung_tu")
    private LocalDate ngay_chung_tu;

    @Column(name = "ma_khoan_muc", length = 50)
    private String ma_khoan_muc;

    @Column(name = "dien_giai", columnDefinition = "TEXT")
    private String dien_giai;

    @Column(name = "doanh_thu_vnd", precision = 18, scale = 2)
    private BigDecimal doanh_thu_vnd;

    @Column(name = "chi_phi_vnd", precision = 18, scale = 2)
    private BigDecimal chi_phi_vnd;

    @Column(name = "source_file", length = 255)
    private String source_file;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime created_at;
}
