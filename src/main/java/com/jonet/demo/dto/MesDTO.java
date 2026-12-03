package com.jonet.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MesDTO {
	private Integer id;
    private String maLenhSx;
    private String maDonVi;
    private LocalDate ngaySanXuat;
    private String caLamViec;
    private String maSanPham;
    private Integer soLuongDat;
    private Integer soLuongLoi;
    private String trangThai;
    
    // Metadata từ luồng Apache NiFi
    private String sourceFile;
    private LocalDateTime createdAt;
}
