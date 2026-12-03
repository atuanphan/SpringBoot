package com.jonet.demo.config;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DynamicExcelExporter {
	public static <T> byte[] exportToExcel(String sheetName, String title, List<ExcelColumnConfig> configs,
			List<T> dataList) throws Exception {
		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {

			Sheet sheet = workbook.createSheet(sheetName);
			sheet.setDisplayGridlines(true); // Hiển thị đường lưới bảng

			// 1. Tạo các Style cơ bản (Header, Body, Number, Date)
			Font headerFont = workbook.createFont();
			headerFont.setFontName("Segoe UI");
			headerFont.setBold(true);
			headerFont.setColor(IndexedColors.WHITE.getIndex());

			CellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setFont(headerFont);
			headerStyle.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setBorderBottom(BorderStyle.THIN);

			CellStyle stringStyle = workbook.createCellStyle();
			stringStyle.setFont(getFont(workbook));
			stringStyle.setAlignment(HorizontalAlignment.LEFT);

			CellStyle numberStyle = workbook.createCellStyle();
			numberStyle.setFont(getFont(workbook));
			numberStyle.setAlignment(HorizontalAlignment.RIGHT);
			numberStyle.setDataFormat(workbook.createDataFormat().getFormat("#,##0"));

			CellStyle currencyStyle = workbook.createCellStyle();
			currencyStyle.setFont(getFont(workbook));
			currencyStyle.setAlignment(HorizontalAlignment.RIGHT);
			currencyStyle.setDataFormat(workbook.createDataFormat().getFormat("#,##0 \"VND\""));

			CellStyle dateStyle = workbook.createCellStyle();
			dateStyle.setFont(getFont(workbook));
			dateStyle.setAlignment(HorizontalAlignment.CENTER);

			// 2. Tạo hàng Tiêu đề lớn (Title) ở dòng đầu tiên
			Row titleRow = sheet.createRow(1);
			Cell titleCell = titleRow.createCell(1);
			titleCell.setCellValue(title);
			Font titleFont = workbook.createFont();
			titleFont.setFontName("Segoe UI");
			titleFont.setFontHeightInPoints((short) 14);
			titleFont.setBold(true);
			CellStyle titleStyle = workbook.createCellStyle();
			titleStyle.setFont(titleFont);
			titleCell.setCellStyle(titleStyle);

			// 3. Tạo hàng Header của bảng (Dòng số 4)
			int rowIdx = 3;
			Row headerRow = sheet.createRow(rowIdx++);
			for (int i = 0; i < configs.size(); i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(configs.get(i).getHeaderName());
				cell.setCellStyle(headerStyle);
			}

			// 4. Đổ dữ liệu động vào từng ô (Sử dụng Reflection)
			for (T data : dataList) {
				Row row = sheet.createRow(rowIdx++);
				Class<?> clazz = data.getClass();

				for (int colIdx = 0; colIdx < configs.size(); colIdx++) {
					ExcelColumnConfig colConfig = configs.get(colIdx);
					Cell cell = row.createCell(colIdx);

					// Dùng Reflection để lấy giá trị của thuộc tính theo tên biến cấu hình
					Field field = clazz.getDeclaredField(colConfig.getFieldName());
					field.setAccessible(true);
					Object value = field.get(data);

					if (value == null) {
						cell.setCellValue("");
						continue;
					}

					// Điền dữ liệu và ép kiểu/định dạng tương ứng theo cấu hình
					switch (colConfig.getType()) {
					case NUMBER:
						cell.setCellValue(Double.parseDouble(value.toString()));
						cell.setCellStyle(numberStyle);
						break;
					case CURRENCY:
						if (value instanceof BigDecimal) {
							cell.setCellValue(((BigDecimal) value).doubleValue());
						} else {
							cell.setCellValue(Double.parseDouble(value.toString()));
						}
						cell.setCellStyle(currencyStyle);
						break;
					case DATE:
						if (value instanceof LocalDate) {
							cell.setCellValue(((LocalDate) value).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
						} else if (value instanceof LocalDateTime) {
							cell.setCellValue(
									((LocalDateTime) value).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
						} else {
							cell.setCellValue(value.toString());
						}
						cell.setCellStyle(dateStyle);
						break;
					default:
						cell.setCellValue(value.toString());
						cell.setCellStyle(stringStyle);
						break;
					}
				}
			}

			// 5. Tự động co giãn độ rộng cột cho vừa văn bản
			for (int i = 0; i < configs.size(); i++) {
				sheet.autoSizeColumn(i);
			}

			workbook.write(out);
			return out.toByteArray();
		}
	}
	
	private static Font getFont(Workbook workbook) {
        Font font = workbook.createFont();
        font.setFontName("Segoe UI");
        font.setFontHeightInPoints((short) 14);
        return font;
    }
}
