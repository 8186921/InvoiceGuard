
package com.sarath.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.sarath.dto.DashboardDTO;
import com.sarath.entity.Invoice;
import com.sarath.service.InvoiceService;
import com.sarath.service.PdfService;
import com.sarath.service.InvoiceExtractionService;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "*")
public class InvoiceController {

    private final InvoiceService invoiceService;
    private final PdfService pdfService;
    private final InvoiceExtractionService extractionService;

    public InvoiceController(
            InvoiceService invoiceService,
            PdfService pdfService,
            InvoiceExtractionService extractionService) {

        this.invoiceService = invoiceService;
        this.pdfService = pdfService;
        this.extractionService = extractionService;
    }

    // Save invoice manually
    @PostMapping
    public Invoice saveInvoice(@RequestBody Invoice invoice) {
        return invoiceService.saveInvoice(invoice);
    }

    // Get all invoices
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    // Upload PDF, extract invoice details and save to Oracle
    @PostMapping(value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadInvoice(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Please select a PDF file.");
        }

        String extractedText = pdfService.extractText(file);
        System.out.println("========== EXTRACTED PDF TEXT ==========");
        System.out.println(extractedText);
        System.out.println("=========================================");
        Invoice invoice =
                extractionService.extractInvoice(extractedText);

        if (invoice.getInvoiceNumber() == null
                || invoice.getTotalAmount() <= 0) {

            return ResponseEntity.badRequest()
                    .body("Could not extract required invoice details.");
        }

        Invoice savedInvoice = invoiceService.saveInvoice(invoice);

        return ResponseEntity.ok(savedInvoice);
    }

    // Get dashboard statistics
    @GetMapping("/dashboard")
    public DashboardDTO getDashboardStatistics() {
        return invoiceService.getDashboardStatistics();
    }

}
