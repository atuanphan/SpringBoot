package com.jonet.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "stg_hr_nhansu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HrNhanSuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ma_nhan_vien", length = 50)
    private String ma_nhan_vien;

    @Column(name = "ho_ten", length = 255)
    private String ho_ten;

    @Column(name = "ma_don_vi", length = 50)
    private String ma_don_vi;

    @Column(name = "ten_don_vi", length = 255)
    private String ten_don_vi;

    @Column(name = "chuc_vu", length = 150)
    private String chuc_vu;

    @Column(name = "ngay_vao_lam")
    private LocalDate ngay_vao_lam;

    @Column(name = "trang_thai", length = 50)
    private String trang_thai;

    @Column(name = "source_file", length = 255)
    private String source_file;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime created_at;
}