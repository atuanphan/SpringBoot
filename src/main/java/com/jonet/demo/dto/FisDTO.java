package com.jonet.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class FisDTO {
	private Integer id;
    private String maGiaoDich;
    private String maDonVi;
    private LocalDate ngayChungTu;
    private String maKhoanMuc;
    private String dienGiai;
    
    // Sử dụng BigDecimal để tránh sai lệch chữ số thập phân khi tính toán tiền tệ
    private BigDecimal doanhThuVnd;
    private BigDecimal chiPhiVnd;
    
    // Metadata từ luồng Apache NiFi
    private String sourceFile;
    private LocalDateTime createdAt;
}
