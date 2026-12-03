package com.jonet.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "stg_mes_sanxuat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MesSanXuatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ma_lenh_sx", length = 50)
    private String ma_lenh_sx;

    @Column(name = "ma_don_vi", length = 50)
    private String ma_don_vi;

    @Column(name = "ngay_san_xuat")
    private LocalDate ngay_san_xuat;

    @Column(name = "ca_lam_viec", length = 50)
    private String ca_lam_viec;

    @Column(name = "ma_san_pham", length = 50)
    private String ma_san_pham;

    @Column(name = "so_luong_dat")
    private Integer so_luong_dat;

    @Column(name = "so_luong_loi")
    private Integer so_luong_loi;

    @Column(name = "trang_thai", length = 50)
    private String trang_thai;

    @Column(name = "source_file", length = 255)
    private String source_file;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime created_at;
}
