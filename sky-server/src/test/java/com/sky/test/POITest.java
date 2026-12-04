package com.sky.test;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * Apache POI 入门案例（对应讲义 day12 第 2.2 节）
 * <p>
 * 演示两件事：
 * 1. 把内存中的 Excel 对象写入磁盘文件；
 * 2. 从磁盘上的 Excel 文件读取单元格内容。
 * <p>
 * 行号、列号都从 0 开始：createRow(0) 是第 1 行，createCell(1) 是第 2 列（B 列）。
 * 注意：本类只是入门演示，直接运行 main 方法即可，不需要启动 Spring Boot。
 */
public class POITest {

    /** 演示用的 Excel 文件路径 */
    private static final String FILE_PATH = "D:\\itcast.xlsx";

    /**
     * 将数据写入 Excel 文件
     * @throws Exception IO 异常
     */
    public static void write() throws Exception {
        try (XSSFWorkbook excel = new XSSFWorkbook();
             FileOutputStream out = new FileOutputStream(FILE_PATH)) {

            // 在内存中创建一个 Sheet 页
            XSSFSheet sheet = excel.createSheet("itcast");

            // 第 1 行：表头
            XSSFRow row1 = sheet.createRow(0);
            row1.createCell(1).setCellValue("姓名");
            row1.createCell(2).setCellValue("城市");

            // 第 2 行
            XSSFRow row2 = sheet.createRow(1);
            row2.createCell(1).setCellValue("张三");
            row2.createCell(2).setCellValue("北京");

            // 第 3 行
            XSSFRow row3 = sheet.createRow(2);
            row3.createCell(1).setCellValue("李四");
            row3.createCell(2).setCellValue("上海");

            // 通过输出流将内存中的 Excel 写入磁盘
            excel.write(out);
        }

        System.out.println("写入完成：" + FILE_PATH);
    }

    /**
     * 读取 Excel 文件中的数据
     * @throws Exception IO 异常
     */
    public static void read() throws Exception {
        try (FileInputStream in = new FileInputStream(FILE_PATH);
             XSSFWorkbook excel = new XSSFWorkbook(in)) {

            // 获取第 1 个 Sheet 页
            XSSFSheet sheet = excel.getSheetAt(0);
            // 最后一行的行号（从 0 开始）
            int lastRowNum = sheet.getLastRowNum();

            for (int i = 0; i <= lastRowNum; i++) {
                XSSFRow row = sheet.getRow(i);
                XSSFCell cell1 = row.getCell(1);
                XSSFCell cell2 = row.getCell(2);
                System.out.println(cell1.getStringCellValue() + " " + cell2.getStringCellValue());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        write();
        read();
    }
}
