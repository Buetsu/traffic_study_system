package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfWriter;

/**
 * 訓練記録に基づくPDFレポート出力用Servlet
 */
@WebServlet("/admin/report/export")
public class ReportExportServlet extends HttpServlet {

    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idStr = request.getParameter("trainingId");
        if (idStr == null || idStr.trim().isEmpty()) {
            throw new ServletException("訓練記録IDは必須です。");
        }

        Long trainingId;
        try {
            trainingId = Long.valueOf(idStr.trim());
        } catch (NumberFormatException e) {
            throw new ServletException("訓練記録IDの形式が正しくありません。", e);
        }

        TrainingRecordVO record = trainingRecordService.getRecordDetail(trainingId);
        String reportId = "TR" + record.getId();
        String studentName = record.getStudentName();
        String levelText = record.getLevelText();
        String scoreStr = record.getScore() == null ? "-" : String.valueOf(record.getScore());
        String summary = record.getSummary();

        String fileName = ("訓練診断レポート-" + (studentName == null ? "" : studentName) + ".pdf");
        String encodedFileName = new String(fileName.getBytes(StandardCharsets.UTF_8), "ISO-8859-1");

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedFileName + "\"");

        try (OutputStream os = response.getOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, os);
            document.open();

            BaseFont bf = BaseFont.createFont("STSongStd-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
            Font titleFont = new Font(bf, 18, com.lowagie.text.Font.BOLD);
            Font normalFont = new Font(bf, 12, com.lowagie.text.Font.NORMAL);

            document.add(new Paragraph("交通安全訓練診断レポート", titleFont));
            document.add(new Paragraph(" ", normalFont));

            document.add(new Paragraph("レポート番号：" + reportId, normalFont));
            document.add(new Paragraph("学生氏名：" + (studentName == null ? "-" : studentName), normalFont));
            document.add(new Paragraph("総合評価：" + (levelText == null ? "-" : levelText), normalFont));
            document.add(new Paragraph("総合得点：" + scoreStr, normalFont));
            document.add(new Paragraph(" ", normalFont));

            document.add(new Paragraph("診断サマリー：", normalFont));
            document.add(new Paragraph(summary == null ? "-" : summary, normalFont));

            document.close();
        } catch (DocumentException e) {
            throw new ServletException("PDFの生成に失敗しました。", e);
        }
    }
}