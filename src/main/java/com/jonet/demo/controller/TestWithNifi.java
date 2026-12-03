package com.jonet.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jonet.demo.entity.FisTaiChinhEntity;
import com.jonet.demo.entity.HrNhanSuEntity;
import com.jonet.demo.entity.MesSanXuatEntity;
import com.jonet.demo.repository.FisTaiChinhRepository;
import com.jonet.demo.repository.HrNhanSuRepository;
import com.jonet.demo.repository.MesSanXuatRepository;
import com.jonet.demo.service.NifiService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class TestWithNifi {
	private final NifiService nifiService;
	private final HrNhanSuRepository hrNhanSuRepository;
	private final FisTaiChinhRepository fisTaiChinhRepository;
	private final MesSanXuatRepository mesSanXuatRepository;
	@PostMapping("/api")
	public ResponseEntity<?> toNifi(@RequestParam("file") MultipartFile file) {
		nifiService.saveFile(file);
		return ResponseEntity.ok("thành công");
	}
 
	//api lấy dữ liệu từ các db về để đổ vào data ware house
	@PostMapping("/api/hrm")
	public ResponseEntity<?> getDataHRM(@RequestBody List<HrNhanSuEntity> dtos) {
		return ResponseEntity.ok(hrNhanSuRepository.saveAll(dtos));
	}
	
	@PostMapping("/api/fis")
	public ResponseEntity<?> getDataFis(@RequestBody List<FisTaiChinhEntity> dtos) {
		return ResponseEntity.ok(fisTaiChinhRepository.saveAll(dtos));
	}
	
	@PostMapping("/api/mes")
	public ResponseEntity<?> getDataMes(@RequestBody List<MesSanXuatEntity> dtos) {
		return ResponseEntity.ok(mesSanXuatRepository.saveAll(dtos));
	}
}
