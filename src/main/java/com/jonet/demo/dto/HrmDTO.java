package com.jonet.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class HrmDTO {
	private Integer id;
    private String maNhanVien;
    private String hoTen;
    private String maDonVi;
    private String tenDonVi;
    private String chucVu;
    private LocalDate ngayVaoLam;
    private String trangThai;
    
    // Metadata từ luồng Apache NiFi
    private String sourceFile;
    private LocalDateTime createdAt;
}
