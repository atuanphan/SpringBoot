package com.jonet.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jonet.demo.entity.HrNhanSuEntity;
import com.jonet.demo.repository.HrNhanSuRepository;
import com.jonet.demo.service.BatchService;
import com.jonet.demo.service.NifiService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/excel")
@RequiredArgsConstructor
public class ExcelController {
	private final HrNhanSuRepository hrNhanSuRepository;
	private final BatchService batchService;
	private final NifiService nifiService;
	@PostMapping
	public ResponseEntity<?> importExcel(@RequestParam("file") MultipartFile multipartFile, @RequestParam("code") String code) {
		batchService.importExcel(multipartFile, code);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	@GetMapping
	public ResponseEntity<?> exportExcel(HttpServletResponse response, @RequestParam("id") UUID id, @RequestParam("code") String code) {
		batchService.exportExcel(response, "data", id, code);
		return ResponseEntity.ok("success");
	}

	@GetMapping("/download/hr")
    public ResponseEntity<byte[]> downloadHrReport() throws Exception {
        List<HrNhanSuEntity> data = hrNhanSuRepository.findAll();
        byte[] excelBytes = nifiService.downloadHrExcel(data);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=He_Thong_Nhan_Su1.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excelBytes);
    }
}
