package com.rental.service;

import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.rental.entity.Lease;
import com.rental.repository.LeaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class AgreementService {

    private final LeaseRepository leaseRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public String generateAgreement(Long leaseId) throws IOException {
        Lease lease = leaseRepository.findById(leaseId)
                .orElseThrow(() -> new RuntimeException("Lease not found"));

        String fileName = "agreement_lease_" + leaseId + ".pdf";
        String filePath = uploadDir + "agreements/" + fileName;
        new File(uploadDir + "agreements/").mkdirs();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy");
        String tenantName = lease.getTenant().getUser().getFullName();
        String propertyAddress = lease.getProperty().getAddress() + ", " + lease.getProperty().getCity();

        PdfWriter writer = new PdfWriter(filePath);
        PdfDocument pdf = new PdfDocument(writer);
        Document doc = new Document(pdf);

        doc.add(new Paragraph("RENTAL AGREEMENT")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold().setFontSize(18));

        doc.add(new Paragraph("\nThis Rental Agreement is entered into on " +
                lease.getCreatedAt().format(DateTimeFormatter.ofPattern("dd MMM yyyy")) + "\n"));

        doc.add(new Paragraph("PARTIES")
                .setBold().setFontSize(13));
        doc.add(new Paragraph("Landlord: " + lease.getProperty().getOwner().getFullName()));
        doc.add(new Paragraph("Tenant: " + tenantName));

        doc.add(new Paragraph("\nPROPERTY DETAILS").setBold().setFontSize(13));
        doc.add(new Paragraph("Address: " + propertyAddress));
        doc.add(new Paragraph("Type: " + lease.getProperty().getPropertyType()));

        doc.add(new Paragraph("\nLEASE TERMS").setBold().setFontSize(13));
        doc.add(new Paragraph("Lease Start: " + lease.getStartDate().format(fmt)));
        doc.add(new Paragraph("Lease End:   " + lease.getEndDate().format(fmt)));
        doc.add(new Paragraph("Monthly Rent: ₹" + lease.getMonthlyRent()));
        doc.add(new Paragraph("Security Deposit: ₹" + lease.getSecurityDeposit()));
        doc.add(new Paragraph("Rent Due Day: " + lease.getRentDueDay() + " of each month"));
        doc.add(new Paragraph("Late Fee: " + lease.getLateFeePercent() + "% of monthly rent"));

        doc.add(new Paragraph("\nTERMS & CONDITIONS").setBold().setFontSize(13));
        doc.add(new Paragraph(
                "1. The tenant agrees to pay rent on or before the due date each month.\n" +
                "2. The tenant shall maintain the property in good condition.\n" +
                "3. Sub-letting is not permitted without written consent of the landlord.\n" +
                "4. Either party may terminate this agreement with 30 days written notice.\n" +
                "5. The security deposit will be refunded within 30 days of vacating, subject to deductions."));

        doc.add(new Paragraph("\n\nSignatures").setBold());
        doc.add(new Paragraph("\nLandlord: ____________________    Date: __________"));
        doc.add(new Paragraph("\nTenant:   ____________________    Date: __________"));

        doc.close();

        lease.setAgreementPdfUrl(filePath);
        leaseRepository.save(lease);
        return filePath;
    }
}
