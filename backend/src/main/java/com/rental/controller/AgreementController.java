package com.rental.controller;

import com.rental.service.AgreementService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/agreements")
@RequiredArgsConstructor
public class AgreementController {

    private final AgreementService agreementService;

    @PostMapping("/generate/{leaseId}")
    public ResponseEntity<String> generate(@PathVariable Long leaseId) throws IOException {
        String path = agreementService.generateAgreement(leaseId);
        return ResponseEntity.ok("Agreement generated: " + path);
    }

    @GetMapping("/download/{leaseId}")
    public ResponseEntity<FileSystemResource> download(@PathVariable Long leaseId) throws IOException {
        String path = agreementService.generateAgreement(leaseId);
        File file = new File(path);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename("agreement_" + leaseId + ".pdf").build());
        return ResponseEntity.ok().headers(headers).body(new FileSystemResource(file));
    }
}
