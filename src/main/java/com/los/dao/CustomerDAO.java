package com.los.dao;

import com.los.model.Customer;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Raw JDBC DAO for Customer management.
 */
// [Hinglish] Ye DAO class customer ke records ko 'customer' table mein insert, search aur check karne ke liye raw JDBC operations handle karta hai.
public class CustomerDAO {

    // [Hinglish] Ye method naye Customer ki details (DOB, mobile, address, KYC aur UTC created_at) ko 'customer' table mein insert karta hai; return type void hai.
    public void insert(Connection conn, Customer customer) throws SQLException {
        String sql = """
            INSERT INTO customer (customer_id, name, date_of_birth, mobile, address, kyc_details, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getCustomerId());
            ps.setString(2, customer.getName());
            ps.setDate(3, Date.valueOf(customer.getDateOfBirth()));
            ps.setString(4, customer.getMobile());
            ps.setString(5, customer.getAddress());
            ps.setString(6, customer.getKycDetails());
            OffsetDateTime createdAt = customer.getCreatedAt() != null ? customer.getCreatedAt() : OffsetDateTime.now();
            ps.setTimestamp(7, Timestamp.valueOf(createdAt.atZoneSameInstant(ZoneOffset.UTC).toLocalDateTime()));
            ps.executeUpdate();
        }
    }

    // [Hinglish] Ye method customerId ke zariye 'customer' table se customer record dhoondhta hai aur Optional<Customer> return karta hai.
    public Optional<Customer> findById(Connection conn, String customerId) throws SQLException {
        String sql = "SELECT customer_id, name, date_of_birth, mobile, address, kyc_details, created_at FROM customer WHERE customer_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
            }
        }
        return Optional.empty();
    }

    // [Hinglish] Ye method mobile number ke base par 'customer' table se customer record search karta hai aur Optional<Customer> return karta hai.
    public Optional<Customer> findByMobile(Connection conn, String mobile) throws SQLException {
        String sql = "SELECT customer_id, name, date_of_birth, mobile, address, kyc_details, created_at FROM customer WHERE mobile = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mobile);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
            }
        }
        return Optional.empty();
    }

    // [Hinglish] Ye method check karta hai ki di gayi customerId pehle se database mein maujood hai ya nahi, aur boolean (true/false) return karta hai.
    public boolean existsById(Connection conn, String customerId) throws SQLException {
        String sql = "SELECT 1 FROM customer WHERE customer_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // [Hinglish] Ye method check karta hai ki diya gaya mobile number pehle se kisi customer ke paas registered hai ya nahi, aur boolean return karta hai.
    public boolean existsByMobile(Connection conn, String mobile) throws SQLException {
        String sql = "SELECT 1 FROM customer WHERE mobile = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mobile);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // [Hinglish] Ye method saare customers ko created_at descending order (latest pehle) mein fetch karke List<Customer> return karta hai.
    public List<Customer> findAll(Connection conn) throws SQLException {
        String sql = "SELECT customer_id, name, date_of_birth, mobile, address, kyc_details, created_at FROM customer ORDER BY created_at DESC";
        List<Customer> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    // [Hinglish] Ye helper method ResultSet ki row ko Customer model object mein map karta hai (DOB ko LocalDate aur created_at ko UTC OffsetDateTime mein convert karke) aur Customer return karta hai.
    private Customer mapResultSet(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setCustomerId(rs.getString("customer_id"));
        c.setName(rs.getString("name"));
        Date dob = rs.getDate("date_of_birth");
        if (dob != null) {
            c.setDateOfBirth(dob.toLocalDate());
        }
        c.setMobile(rs.getString("mobile"));
        c.setAddress(rs.getString("address"));
        c.setKycDetails(rs.getString("kyc_details"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            c.setCreatedAt(ts.toInstant().atOffset(ZoneOffset.UTC));
        }
        return c;
    }
}
