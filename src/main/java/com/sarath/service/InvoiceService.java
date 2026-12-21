
package com.sarath.service;

import java.math.BigDecimal;
import java.util.List;
import com.sarath.dto.DashboardDTO;
import org.springframework.stereotype.Service;

import com.sarath.entity.Invoice;
import com.sarath.exception.DuplicateInvoiceException;
import com.sarath.repository.InvoiceRepository;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    // Save invoice with duplicate checking and validation
    public Invoice saveInvoice(Invoice invoice) {

        // 1. Check duplicate invoice number
        if (invoiceRepository.existsByInvoiceNumber(
                invoice.getInvoiceNumber())) {

            throw new DuplicateInvoiceException(
                    "Duplicate invoice! Invoice number already exists: "
                    + invoice.getInvoiceNumber());
        }

        // 2. Validate invoice
        String validationStatus = validateInvoice(invoice);

        invoice.setStatus(validationStatus);

        // 3. Save invoice
        return invoiceRepository.save(invoice);
    }

    // Invoice validation
    private String validateInvoice(Invoice invoice) {

        // Check required fields
        if (invoice.getInvoiceNumber() == null
                || invoice.getInvoiceNumber().isBlank()
                || invoice.getVendorName() == null
                || invoice.getVendorName().isBlank()
                || invoice.getCustomerName() == null
                || invoice.getCustomerName().isBlank()) {

            return "Review";
        }

        // Calculate subtotal + GST using BigDecimal
        BigDecimal calculatedTotal =
                invoice.getSubtotal().add(invoice.getGstAmount());

        // Compare calculated amount with invoice total
        if (calculatedTotal.compareTo(
                BigDecimal.valueOf(invoice.getTotalAmount())) != 0) {

            return "Risk";
        }

        return "Safe";
    }

    // Get all invoices
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    // Get dashboard statistics
    public DashboardDTO getDashboardStatistics() {

        List<Invoice> invoices = invoiceRepository.findAll();

        long totalInvoices = invoices.size();

        long safeInvoices = invoices.stream()
                .filter(invoice -> "Safe".equalsIgnoreCase(invoice.getStatus()))
                .count();

        long riskInvoices = invoices.stream()
                .filter(invoice -> "Risk".equalsIgnoreCase(invoice.getStatus()))
                .count();

        long reviewInvoices = invoices.stream()
                .filter(invoice -> "Review".equalsIgnoreCase(invoice.getStatus()))
                .count();

        double totalAmount = invoices.stream()
                .mapToDouble(Invoice::getTotalAmount)
                .sum();

        return new DashboardDTO(
                totalInvoices,
                safeInvoices,
                riskInvoices,
                reviewInvoices,
                totalAmount
        );
    }

}
