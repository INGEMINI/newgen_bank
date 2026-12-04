package com.los.service;

import com.los.config.AppConfig;
import com.los.config.DatabaseConfig;
import com.los.dao.ReportsDAO;
import com.los.model.ApplicationRegisterItem;
import com.los.model.ApplicationStatus;
import com.los.model.CustomerWithoutDisbursementItem;
import com.los.model.DataAccessException;
import com.los.model.DisbursementSummaryItem;
import com.los.model.OverdueReviewItem;
import com.los.model.PipelineSummaryItem;
import com.los.model.ProductType;
import com.los.model.RepeatApplicantItem;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

/**
 * Service orchestrating reporting queries and analytics.
 */
// [Hinglish] Ye service class loan applications, pipeline summaries, disbursements, overdue reviews aur repeat applicants se judi sabhi reporting queries handle karti hai.
public class ReportService {

    private final ReportsDAO reportsDAO;
    private final AppConfig config;

    // [Hinglish] Default constructor jo ReportsDAO aur AppConfig ke default instances initialize karta hai.
    public ReportService() {
        this.reportsDAO = new ReportsDAO();
        this.config = AppConfig.getInstance();
    }

    // [Hinglish] Parameterized constructor jo testing ya custom configuration ke liye ReportsDAO aur AppConfig inject karta hai.
    public ReportService(ReportsDAO reportsDAO, AppConfig config) {
        this.reportsDAO = reportsDAO;
        this.config = config;
    }

    // [Hinglish] Ye method product aur status filters ke hisaab se Application Register items ki list database se fetch karke return karta hai.
    public List<ApplicationRegisterItem> getApplicationRegister(ProductType product, ApplicationStatus status) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getApplicationRegister(conn, product, status);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Application Register: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method har loan product ke hisaab se pipeline summary report fetch karke return karta hai.
    public List<PipelineSummaryItem> getProductPipelineSummary() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getProductPipelineSummary(conn);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Product Pipeline Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method har branch ke hisaab se loan pipeline summary report fetch karke return karta hai.
    public List<PipelineSummaryItem> getBranchPipelineSummary() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getBranchPipelineSummary(conn);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Branch Pipeline Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method start aur end timestamps ke beech daily disbursement summary report fetch karke return karta hai.
    public List<DisbursementSummaryItem> getDisbursementSummaryDaily(OffsetDateTime start, OffsetDateTime end) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getDisbursementSummaryDaily(conn, start, end);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Daily Disbursement Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method start aur end timestamps ke beech monthly disbursement summary report fetch karke return karta hai.
    public List<DisbursementSummaryItem> getDisbursementSummaryMonthly(OffsetDateTime start, OffsetDateTime end) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getDisbursementSummaryMonthly(conn, start, end);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Monthly Disbursement Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method start aur end timestamps ke beech quarterly disbursement summary report fetch karke return karta hai.
    public List<DisbursementSummaryItem> getDisbursementSummaryQuarterly(OffsetDateTime start, OffsetDateTime end) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getDisbursementSummaryQuarterly(conn, start, end);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Quarterly Disbursement Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method start aur end timestamps ke beech branch-wise disbursement summary report fetch karke return karta hai.
    public List<DisbursementSummaryItem> getDisbursementSummaryBranch(OffsetDateTime start, OffsetDateTime end) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getDisbursementSummaryBranch(conn, start, end);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Branch Disbursement Summary: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method configured business date aur overdue threshold days ke basis par overdue review applications ki list return karta hai.
    public List<OverdueReviewItem> getOverdueReviews() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            LocalDate bDate = config.getBusinessDate();
            int threshold = config.getOverdueThresholdDays();
            return reportsDAO.getOverdueReviews(conn, bDate, threshold);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Overdue Reviews report: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method un customers ki list return karta hai jinka koi bhi loan disburse nahi hua hai.
    public List<CustomerWithoutDisbursementItem> getCustomersWithoutDisbursement() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getCustomersWithoutDisbursement(conn);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Customers Without Disbursement report: " + e.getMessage(), e);
        }
    }

    // [Hinglish] Ye method repeat applicants (ek se zyada loan apply karne wale customers) ki list fetch karke return karta hai.
    public List<RepeatApplicantItem> getRepeatApplicants() {
        try (Connection conn = DatabaseConfig.getConnection()) {
            return reportsDAO.getRepeatApplicants(conn);
        } catch (SQLException e) {
            throw new DataAccessException("Failed to generate Repeat Applicants report: " + e.getMessage(), e);
        }
    }
}
