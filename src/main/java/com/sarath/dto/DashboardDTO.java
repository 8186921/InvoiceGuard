
package com.sarath.dto;

public class DashboardDTO {

    private long totalInvoices;
    private long safeInvoices;
    private long riskInvoices;
    private long reviewInvoices;
    private double totalAmount;

    public DashboardDTO() {
    }

    public DashboardDTO(long totalInvoices,
                        long safeInvoices,
                        long riskInvoices,
                        long reviewInvoices,
                        double totalAmount) {

        this.totalInvoices = totalInvoices;
        this.safeInvoices = safeInvoices;
        this.riskInvoices = riskInvoices;
        this.reviewInvoices = reviewInvoices;
        this.totalAmount = totalAmount;
    }

    public long getTotalInvoices() {
        return totalInvoices;
    }

    public void setTotalInvoices(long totalInvoices) {
        this.totalInvoices = totalInvoices;
    }

    public long getSafeInvoices() {
        return safeInvoices;
    }

    public void setSafeInvoices(long safeInvoices) {
        this.safeInvoices = safeInvoices;
    }

    public long getRiskInvoices() {
        return riskInvoices;
    }

    public void setRiskInvoices(long riskInvoices) {
        this.riskInvoices = riskInvoices;
    }

    public long getReviewInvoices() {
        return reviewInvoices;
    }

    public void setReviewInvoices(long reviewInvoices) {
        this.reviewInvoices = reviewInvoices;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
