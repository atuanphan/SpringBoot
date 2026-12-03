package com.jonet.demo.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jonet.demo.config.DynamicExcelExporter;
import com.jonet.demo.config.ExcelColumnConfig;
import com.jonet.demo.entity.HrNhanSuEntity;

@Service
public class NifiService {
	private final String UPLOAD_DIR = "D:/BackendJava/ecotel/docs/nifi_data/excel";

	public String saveFile(MultipartFile file) {

		Path uploadPath = Paths.get(UPLOAD_DIR);

		// Ghi file vào thư mục
		try {
			// Tạo thư mục nếu chưa tồn tại
			if (!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}

			String fileName = file.getOriginalFilename();

			Path filePath = uploadPath.resolve(fileName);
			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
			return filePath.toString();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public byte[] downloadHrExcel(List<HrNhanSuEntity> data) throws Exception {
	    List<ExcelColumnConfig> configs = List.of(
	        new ExcelColumnConfig("Mã Nhân Viên", "ma_nhan_vien", ExcelColumnConfig.ColumnType.STRING),
	        new ExcelColumnConfig("Họ Tên", "ho_ten", ExcelColumnConfig.ColumnType.STRING),
	        new ExcelColumnConfig("Mã Đơn Vị", "ma_don_vi", ExcelColumnConfig.ColumnType.STRING),
	        new ExcelColumnConfig("Chức Vụ", "chuc_vu", ExcelColumnConfig.ColumnType.STRING),
	        new ExcelColumnConfig("Ngày Vào Làm", "ngay_vao_lam", ExcelColumnConfig.ColumnType.DATE),
	        new ExcelColumnConfig("Trạng Thái", "trang_thai", ExcelColumnConfig.ColumnType.STRING)
	    );
	    
	    return DynamicExcelExporter.exportToExcel("Nhan_Su", "DANH SÁCH NHÂN SỰ TẦNG STAGING", configs, data);
	}
}
