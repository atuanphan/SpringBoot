package com.jonet.demo.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExcelColumnConfig {
    private String headerName;  // Tên hiển thị trên hàng đầu tiên của Excel (Ví dụ: "Mã Nhân Viên")
    private String fieldName;   // Tên biến chính xác trong DTO/Entity (Ví dụ: "maNhanVien")
    private ColumnType type;    // Kiểu dữ liệu để hàm tự động căn lề và định dạng số/ngày

    public enum ColumnType {
        STRING, NUMBER, CURRENCY, DATE
    }
}
