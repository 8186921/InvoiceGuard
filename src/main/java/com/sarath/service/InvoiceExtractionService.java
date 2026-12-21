
package com.sarath.service;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.sarath.entity.Invoice;

@Service
public class InvoiceExtractionService {

    public Invoice extractInvoice(String text) {

        Invoice invoice = new Invoice();

        // Extract vendor name from the first non-empty line
        for (String line : text.split("\\R")) {
            if (!line.isBlank()) {
                invoice.setVendorName(line.trim());
                break;
            }
        }

        // Extract invoice number (supports colon)
        invoice.setInvoiceNumber(
                extract(text, "Invoice Number\\s*:?\\s*([A-Za-z0-9-]+)"));

        // Extract invoice date
        invoice.setInvoiceDate(
                extract(text, "Invoice Date\\s*:?\\s*(\\d{1,2}-[A-Za-z]{3}-\\d{4}|\\d{4}-\\d{2}-\\d{2})"));

        // Extract due date
        invoice.setDueDate(
                extract(text, "Due Date\\s*:?\\s*(\\d{1,2}-[A-Za-z]{3}-\\d{4}|\\d{4}-\\d{2}-\\d{2})"));

        // Extract customer name
        invoice.setCustomerName(
                extract(text, "Bill To\\s+([^\\r\\n]+)"));

        // Extract subtotal
        String subtotal = extract(
                text, "Subtotal\\s*[^\\d\\r\\n]*([\\d,]+\\.\\d{2})");

        // Extract GST
        String gst = extract(
                text, "GST\\s*\\(\\d+%\\)\\s*[^\\d\\r\\n]*([\\d,]+\\.\\d{2})");

        // Extract total amount
        String total = extract(
                text, "Total Amount\\s*[^\\d\\r\\n]*([\\d,]+\\.\\d{2})");

        if (subtotal != null) {
            invoice.setSubtotal(
                    new BigDecimal(subtotal.replace(",", "")));
        }

        if (gst != null) {
            invoice.setGstAmount(
                    new BigDecimal(gst.replace(",", "")));
        }

        if (total != null) {
            invoice.setTotalAmount(
                    Double.parseDouble(total.replace(",", "")));
        }

        invoice.setStatus("Review");

        return invoice;
    }

    private String extract(String text, String regex) {

        Pattern pattern = Pattern.compile(
                regex,
                Pattern.CASE_INSENSITIVE | Pattern.MULTILINE);

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return null;
    }
}
