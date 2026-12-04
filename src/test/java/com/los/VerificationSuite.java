package com.los;

import com.los.config.IndianCurrencyFormatter;
import com.los.model.ApplicationStatus;
import com.los.model.Customer;
import com.los.model.EligibilityResult;
import com.los.model.LoanApplication;
import com.los.model.ProductType;
import com.los.service.EligibilityRuleEngine;
import com.los.service.FinancialCalculationService;

import java.math.BigDecimal;
import java.time.LocalDate;

// [Hinglish] Ye standalone verification suite class Mini LOS ke sabhi core financial formulas, state transitions, eligibility checks, RBAC aur DB/Supabase configs ko bina JUnit runner ke run karke verify karti hai.
/**
 * Self-contained executable verification test runner.
 * Runs all financial formulas, state transitions, boundary conditions, and underwriting checks.
 */
public class VerificationSuite {

    private static int passed = 0;
    private static int failed = 0;

    // [Hinglish] Ye main entry point hai jo saare verification test methods ko ek-ek karke chalata hai, summary print karta hai aur kisi bhi failure par exit code 1 ke saath band hota hai. Koi value return nahi karta.
    public static void main(String[] args) {
        System.out.println("================================================================================");
        System.out.println("   RUNNING MINI LOS ENTERPRISE VERIFICATION SUITE (JAVA 21)                     ");
        System.out.println("================================================================================");

        testFinancialEmiFormula();
        testFoirCalculation();
        testCompletedAge();
        testIndianCurrencyFormatter();
        testStateTransitions();
        testTerminalStatuses();
        testEligibilityAgeBoundaries();
        testEligibilityPersonalAmountBounds();
        testEligibilityEducationAmountBounds();
        testEligibilityFoirBoundary();
        testNonShortCircuitingRuleEngine();
        testRoleBasedAccessControl();
        testSupabaseConfiguration();
        testDBConnectionAndUtilityService();

        System.out.println("================================================================================");
        System.out.printf("   TEST SUITE EXECUTION SUMMARY: %d PASSED | %d FAILED%n", passed, failed);
        System.out.println("================================================================================");

        if (failed > 0) {
            System.exit(1);
        }
    }

    // [Hinglish] Ye method FinancialCalculationService ke EMI formula ko P=1,00,000, rate=12% aur tenure=12 months ke liye verify karta hai. Koi value return nahi karta.
    private static void testFinancialEmiFormula() {
        FinancialCalculationService service = new FinancialCalculationService();
        BigDecimal p = new BigDecimal("100000.00");
        BigDecimal rate = new BigDecimal("12.00");
        int tenure = 12;

        BigDecimal emi = service.calculateEMI(p, rate, tenure);
        BigDecimal expected = new BigDecimal("8884.88");

        assertCondition("EMI Verification (P=100k, r=12%, n=12 -> 8884.88)", expected.compareTo(emi) == 0,
                "Expected " + expected + " but got " + emi);
    }

    // [Hinglish] Ye method existing obligations aur EMI ko milakar FOIR percentage (37.77%) calculation ko check karta hai. Koi value return nahi karta.
    private static void testFoirCalculation() {
        FinancialCalculationService service = new FinancialCalculationService();
        BigDecimal oblig = new BigDecimal("10000.00");
        BigDecimal emi = new BigDecimal("8884.88");
        BigDecimal income = new BigDecimal("50000.00");

        BigDecimal foir = service.calculateFOIR(oblig, emi, income);
        BigDecimal expected = new BigDecimal("37.77");

        assertCondition("FOIR Calculation ((10000 + 8884.88) / 50000 * 100 -> 37.77%)", expected.compareTo(foir) == 0,
                "Expected " + expected + " but got " + foir);
    }

    // [Hinglish] Ye method DOB se businessDate tak completed age (years) calculate karne ke logic ko verify karta hai. Koi value return nahi karta.
    private static void testCompletedAge() {
        FinancialCalculationService service = new FinancialCalculationService();
        LocalDate dob = LocalDate.of(2000, 1, 15);
        LocalDate bDate = LocalDate.of(2026, 1, 15);

        int age = service.calculateAge(dob, bDate);
        assertCondition("Completed Age via Period.between (2000 to 2026 -> 26 years)", age == 26,
                "Expected 26 but got " + age);
    }

    // [Hinglish] Ye method IndianCurrencyFormatter ke lakh aur thousand comma formatting output ko verify karta hai. Koi value return nahi karta.
    private static void testIndianCurrencyFormatter() {
        String f1 = IndianCurrencyFormatter.format(new BigDecimal("1000000.00"));
        assertCondition("Indian Currency 10 Lakhs -> 10,00,000.00", "10,00,000.00".equals(f1), "Got: " + f1);

        String f2 = IndianCurrencyFormatter.format(new BigDecimal("100000.00"));
        assertCondition("Indian Currency 1 Lakh -> 1,00,000.00", "1,00,000.00".equals(f2), "Got: " + f2);

        String f3 = IndianCurrencyFormatter.format(new BigDecimal("8884.88"));
        assertCondition("Indian Currency 8884.88 -> 8,884.88", "8,884.88".equals(f3), "Got: " + f3);
    }

    // [Hinglish] Ye method ApplicationStatus ke valid aur invalid state transitions ko check karta hai. Koi value return nahi karta.
    private static void testStateTransitions() {
        assertCondition("DRAFT -> UNDER_REVIEW allowed", ApplicationStatus.DRAFT.canTransitionTo(ApplicationStatus.UNDER_REVIEW));
        assertCondition("DRAFT -> REJECTED allowed", ApplicationStatus.DRAFT.canTransitionTo(ApplicationStatus.REJECTED));
        assertCondition("UNDER_REVIEW -> CREDIT_APPROVAL allowed", ApplicationStatus.UNDER_REVIEW.canTransitionTo(ApplicationStatus.CREDIT_APPROVAL));
        assertCondition("UNDER_REVIEW -> REJECTED allowed", ApplicationStatus.UNDER_REVIEW.canTransitionTo(ApplicationStatus.REJECTED));
        assertCondition("CREDIT_APPROVAL -> DISBURSED allowed", ApplicationStatus.CREDIT_APPROVAL.canTransitionTo(ApplicationStatus.DISBURSED));
        assertCondition("DISBURSED -> EXIT allowed", ApplicationStatus.DISBURSED.canTransitionTo(ApplicationStatus.EXIT));

        assertCondition("DRAFT -> DISBURSED rejected", !ApplicationStatus.DRAFT.canTransitionTo(ApplicationStatus.DISBURSED));
        assertCondition("UNDER_REVIEW -> DRAFT rejected", !ApplicationStatus.UNDER_REVIEW.canTransitionTo(ApplicationStatus.DRAFT));
    }

    // [Hinglish] Ye method verify karta hai ki REJECTED aur EXIT terminal statuses hain aur inse koi aage transition allow nahi hota. Koi value return nahi karta.
    private static void testTerminalStatuses() {
        assertCondition("REJECTED is terminal", ApplicationStatus.REJECTED.isTerminal());
        assertCondition("EXIT is terminal", ApplicationStatus.EXIT.isTerminal());
        assertCondition("REJECTED cannot transition anywhere", !ApplicationStatus.REJECTED.canTransitionTo(ApplicationStatus.CREDIT_APPROVAL));
        assertCondition("EXIT cannot transition anywhere", !ApplicationStatus.EXIT.canTransitionTo(ApplicationStatus.DRAFT));
    }

    // [Hinglish] Ye method age eligibility boundaries (21, 20, 60, 61 aur future DOB) par EligibilityRuleEngine ka result check karta hai. Koi value return nahi karta.
    private static void testEligibilityAgeBoundaries() {
        EligibilityRuleEngine engine = new EligibilityRuleEngine();
        LocalDate bDate = LocalDate.of(2026, 11, 24);

        // Age 21
        Customer c21 = createCustomer(bDate.minusYears(21));
        LoanApplication app = createApplication(ProductType.PERSONAL, new BigDecimal("100000.00"), 12, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Age 21 is eligible", engine.evaluate(c21, app, bDate).isEligible());

        // Age 20
        Customer c20 = createCustomer(bDate.minusYears(21).plusDays(1));
        assertCondition("Age 20 is ineligible", !engine.evaluate(c20, app, bDate).isEligible());

        // Age 60
        Customer c60 = createCustomer(bDate.minusYears(60));
        assertCondition("Age 60 is eligible", engine.evaluate(c60, app, bDate).isEligible());

        // Age 61
        Customer c61 = createCustomer(bDate.minusYears(61));
        assertCondition("Age 61 is ineligible", !engine.evaluate(c61, app, bDate).isEligible());

        // Future DOB
        Customer cFuture = createCustomer(bDate.plusDays(1));
        assertCondition("Future DOB is rejected", !engine.evaluate(cFuture, app, bDate).isEligible());
    }

    // [Hinglish] Ye method Personal Loan ki amount limits (50,000 se 5,00,000) ke pass aur fail cases ko verify karta hai. Koi value return nahi karta.
    private static void testEligibilityPersonalAmountBounds() {
        EligibilityRuleEngine engine = new EligibilityRuleEngine();
        LocalDate bDate = LocalDate.of(2026, 11, 24);
        Customer c = createCustomer(bDate.minusYears(30));

        // 49,999 -> Fail
        LoanApplication a1 = createApplication(ProductType.PERSONAL, new BigDecimal("49999.00"), 12, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Personal amount 49,999 fails", !engine.evaluate(c, a1, bDate).isEligible());

        // 50,000 -> Pass
        LoanApplication a2 = createApplication(ProductType.PERSONAL, new BigDecimal("50000.00"), 12, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Personal amount 50,000 passes", engine.evaluate(c, a2, bDate).isEligible());

        // 500,000 -> Pass
        LoanApplication a3 = createApplication(ProductType.PERSONAL, new BigDecimal("500000.00"), 60, new BigDecimal("100000.00"), BigDecimal.ZERO);
        assertCondition("Personal amount 500,000 passes", engine.evaluate(c, a3, bDate).isEligible());

        // 500,001 -> Fail
        LoanApplication a4 = createApplication(ProductType.PERSONAL, new BigDecimal("500001.00"), 60, new BigDecimal("100000.00"), BigDecimal.ZERO);
        assertCondition("Personal amount 500,001 fails", !engine.evaluate(c, a4, bDate).isEligible());
    }

    // [Hinglish] Ye method Education Loan ki amount limits (1,00,000 se 10,00,000) aur max tenure (84 mahine) ko verify karta hai. Koi value return nahi karta.
    private static void testEligibilityEducationAmountBounds() {
        EligibilityRuleEngine engine = new EligibilityRuleEngine();
        LocalDate bDate = LocalDate.of(2026, 11, 24);
        Customer c = createCustomer(bDate.minusYears(25));

        // 99,999 -> Fail
        LoanApplication a1 = createApplication(ProductType.EDUCATION, new BigDecimal("99999.00"), 12, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Education amount 99,999 fails", !engine.evaluate(c, a1, bDate).isEligible());

        // 100,000 -> Pass
        LoanApplication a2 = createApplication(ProductType.EDUCATION, new BigDecimal("100000.00"), 12, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Education amount 100,000 passes", engine.evaluate(c, a2, bDate).isEligible());

        // 1,000,000 with 84m tenure -> Pass
        LoanApplication a3 = createApplication(ProductType.EDUCATION, new BigDecimal("1000000.00"), 84, new BigDecimal("80000.00"), BigDecimal.ZERO);
        assertCondition("Education amount 1,000,000 passes", engine.evaluate(c, a3, bDate).isEligible());

        // 85m tenure -> Fail
        LoanApplication a4 = createApplication(ProductType.EDUCATION, new BigDecimal("500000.00"), 85, new BigDecimal("50000.00"), BigDecimal.ZERO);
        assertCondition("Education tenure 85m fails", !engine.evaluate(c, a4, bDate).isEligible());
    }

    // [Hinglish] Ye method check karta hai ki exactly 50.00% FOIR pass ho aur 50.00% se zyada FOIR fail ho. Koi value return nahi karta.
    private static void testEligibilityFoirBoundary() {
        EligibilityRuleEngine engine = new EligibilityRuleEngine();
        LocalDate bDate = LocalDate.of(2026, 11, 24);
        Customer c = createCustomer(bDate.minusYears(30));

        // Income = 20,000. Personal loan 50,000, 12m, 12%. EMI = 4,442.44
        // If obligations = 5,557.56 -> Total = 10,000.00 -> FOIR = 50.00% -> Pass
        LoanApplication aPass = createApplication(ProductType.PERSONAL, new BigDecimal("50000.00"), 12, new BigDecimal("20000.00"), new BigDecimal("5557.56"));
        assertCondition("FOIR exactly 50.00% passes", engine.evaluate(c, aPass, bDate).isEligible());

        // FOIR > 50%
        LoanApplication aFail = createApplication(ProductType.PERSONAL, new BigDecimal("50000.00"), 12, new BigDecimal("20000.00"), new BigDecimal("6000.00"));
        assertCondition("FOIR > 50.00% fails", !engine.evaluate(c, aFail, bDate).isEligible());
    }

    // [Hinglish] Ye method verify karta hai ki jab ek saath kai rules fail hon toh EligibilityRuleEngine sabhi failure reasons collect karta hai. Koi value return nahi karta.
    private static void testNonShortCircuitingRuleEngine() {
        EligibilityRuleEngine engine = new EligibilityRuleEngine();
        LocalDate bDate = LocalDate.of(2026, 11, 24);
        // Violates 4 rules simultaneously
        Customer c = createCustomer(bDate.minusYears(18)); // Age failure
        LoanApplication a = createApplication(ProductType.PERSONAL, new BigDecimal("10000.00"), 6, new BigDecimal("5000.00"), new BigDecimal("10000.00"));
        // Amount failure, tenure failure, income failure, FOIR failure

        EligibilityResult res = engine.evaluate(c, a, bDate);
        assertCondition("Non-short-circuiting rule engine collects all failures", res.getReasons().size() >= 4,
                "Expected >= 4 reasons, but got " + res.getReasons().size() + ": " + res.getReasons());
    }

    // [Hinglish] Ye method sabhi 5 user roles (LOAN_OFFICER, CREDIT_OFFICER, DISBURSEMENT_OFFICER, AUDITOR, ADMIN) ke permissions verify karta hai. Koi value return nahi karta.
    private static void testRoleBasedAccessControl() {
        com.los.model.UserContext loanOfficer = new com.los.model.UserContext("officer_ramesh", com.los.model.UserRole.LOAN_OFFICER);
        com.los.model.UserContext creditOfficer = new com.los.model.UserContext("credit_priya", com.los.model.UserRole.CREDIT_OFFICER);
        com.los.model.UserContext treasuryOfficer = new com.los.model.UserContext("treasury_amit", com.los.model.UserRole.DISBURSEMENT_OFFICER);
        com.los.model.UserContext auditor = new com.los.model.UserContext("auditor_neha", com.los.model.UserRole.AUDITOR);
        com.los.model.UserContext admin = new com.los.model.UserContext("admin_super", com.los.model.UserRole.ADMIN);

        assertCondition("RBAC: LOAN_OFFICER can create drafts", loanOfficer.hasPermission(com.los.model.Permission.APPLICATION_DRAFT_CREATE));
        assertCondition("RBAC: LOAN_OFFICER cannot review applications", !loanOfficer.hasPermission(com.los.model.Permission.APPLICATION_REVIEW));
        assertCondition("RBAC: CREDIT_OFFICER can review applications", creditOfficer.hasPermission(com.los.model.Permission.APPLICATION_REVIEW));
        assertCondition("RBAC: CREDIT_OFFICER cannot disburse loans", !creditOfficer.hasPermission(com.los.model.Permission.APPLICATION_DISBURSE));
        assertCondition("RBAC: DISBURSEMENT_OFFICER can disburse loans", treasuryOfficer.hasPermission(com.los.model.Permission.APPLICATION_DISBURSE));
        assertCondition("RBAC: AUDITOR has read-only access (cannot create draft)", !auditor.hasPermission(com.los.model.Permission.APPLICATION_DRAFT_CREATE));
        assertCondition("RBAC: AUDITOR can view reports", auditor.hasPermission(com.los.model.Permission.REPORTS_VIEW));
        assertCondition("RBAC: ADMIN has full permissions", admin.hasPermission(com.los.model.Permission.UTILITIES_EXECUTE) && admin.hasPermission(com.los.model.Permission.APPLICATION_DISBURSE));
    }

    // [Hinglish] Ye method AppConfig ke zariye Supabase URL, publishable key, secret key aur JWKS URL configuration loaded hone ki jaanch karta hai. Koi value return nahi karta.
    private static void testSupabaseConfiguration() {
        com.los.config.AppConfig cfg = com.los.config.AppConfig.getInstance();
        assertCondition("Supabase URL configured", cfg.getSupabaseUrl().contains("ciemfotaaupazeqxxuev"));
        assertCondition("Supabase Publishable Key loaded", cfg.getSupabasePublishableKey().startsWith("sb_publishable_"));
        assertCondition("Supabase Secret Key loaded", cfg.getSupabaseSecretKey() != null && !cfg.getSupabaseSecretKey().isEmpty());
        assertCondition("Supabase JWKS URL configured", cfg.getSupabaseJwksUrl().contains("jwks.json"));
    }

    // [Hinglish] Ye method DBConnection ki URL, user, host extraction, password masking aur UtilityService instantiation ko verify karta hai. Koi value return nahi karta.
    private static void testDBConnectionAndUtilityService() {
        String dbUrl = com.los.config.DBConnection.getDbUrl();
        assertCondition("DBConnection: Resolves JDBC URL", dbUrl != null && dbUrl.startsWith("jdbc:postgresql://"), "Got: " + dbUrl);

        String dbUser = com.los.config.DBConnection.getDbUser();
        assertCondition("DBConnection: Resolves DB User", dbUser != null && !dbUser.isEmpty(), "Got: " + dbUser);

        String host = com.los.config.DBConnection.getDatabaseHost();
        assertCondition("DBConnection: Extracts host from DB_URL", host != null && !host.equals("unknown-host"), "Got host: " + host);

        String masked = com.los.config.DBConnection.getMaskedUrl();
        assertCondition("DBConnection: Masks password in URL", !masked.contains("password=postgres"), "Got: " + masked);

        com.los.service.UtilityService utilityService = new com.los.service.UtilityService();
        assertCondition("UtilityService: Instantiated successfully", utilityService != null);
    }

    // [Hinglish] Ye helper method di gayi dob ke saath ek test Customer object banata hai aur return karta hai.
    private static Customer createCustomer(LocalDate dob) {
        Customer c = new Customer();
        c.setCustomerId("CUST-999999");
        c.setName("Test Runner Customer");
        c.setMobile("9999999999");
        c.setDateOfBirth(dob);
        c.setAddress("Test St");
        c.setKycDetails("PAN999");
        return c;
    }

    // [Hinglish] Ye helper method product, amount, tenure, income aur existing obligations parameters ke saath ek test LoanApplication object banakar return karta hai.
    private static LoanApplication createApplication(ProductType product, BigDecimal amount, int tenure, BigDecimal income, BigDecimal oblig) {
        LoanApplication app = new LoanApplication();
        app.setCustomerId("CUST-999999");
        app.setProduct(product);
        app.setRequestedAmount(amount);
        app.setTenureMonths(tenure);
        app.setMonthlyIncome(income);
        app.setExistingMonthlyObligations(oblig);
        app.setBranchCode("BR001");
        app.setBranchName("Headquarters");
        return app;
    }

    // [Hinglish] Ye overloaded helper method testName aur boolean condition check karta hai aur bina errorDetail ke main assertCondition method ko call karta hai. Koi value return nahi karta.
    private static void assertCondition(String testName, boolean condition) {
        assertCondition(testName, condition, "");
    }

    // [Hinglish] Ye assertion helper method testName ke liye condition check karta hai, pass/fail console par print karta hai aur passed ya failed counter update karta hai. Koi value return nahi karta.
    private static void assertCondition(String testName, boolean condition, String errorDetail) {
        if (condition) {
            System.out.printf("  [PASS] %s%n", testName);
            passed++;
        } else {
            System.err.printf("  [FAIL] %s - %s%n", testName, errorDetail);
            failed++;
        }
    }
}
