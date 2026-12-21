package com.sarath.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sarath.entity.Invoice;

public interface InvoiceRepository
        extends JpaRepository<Invoice, Long> {

    boolean existsByInvoiceNumber(String invoiceNumber);
}