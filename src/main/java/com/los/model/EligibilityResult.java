package com.los.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Result of Underwriting & Eligibility Evaluation.
 */
// [Hinglish] Ye immutable model class loan underwriting aur eligibility evaluation ka result (eligible status, proposed EMI, FOIR% aur reasons) store karti hai.
public class EligibilityResult {

    private final boolean eligible;
    private final BigDecimal proposedEmi;
    private final BigDecimal foirPercentage;
    private final List<String> reasons;

    // [Hinglish] Ye constructor eligibility status, proposedEmi, foirPercentage aur reasons list (null hone par empty list) ke saath EligibilityResult banata hai.
    public EligibilityResult(boolean eligible, BigDecimal proposedEmi, BigDecimal foirPercentage, List<String> reasons) {
        this.eligible = eligible;
        this.proposedEmi = proposedEmi;
        this.foirPercentage = foirPercentage;
        this.reasons = reasons != null ? new ArrayList<>(reasons) : new ArrayList<>();
    }

    // [Hinglish] Ye method batata hai ki applicant loan ke liye eligible hai ya nahi (boolean return karta hai).
    public boolean isEligible() {
        return eligible;
    }

    // [Hinglish] Ye method calculated proposed EMI amount return karta hai.
    public BigDecimal getProposedEmi() {
        return proposedEmi;
    }

    // [Hinglish] Ye method calculated FOIR (Fixed Obligation to Income Ratio) percentage return karta hai.
    public BigDecimal getFoirPercentage() {
        return foirPercentage;
    }

    // [Hinglish] Ye method eligibility/rejection reasons ki ek defensive copy list return karta hai.
    public List<String> getReasons() {
        return new ArrayList<>(reasons);
    }

    // [Hinglish] Ye method reasons list ko " | " se jodkar readable string banata hai; agar list khali ho toh default pass message return karta hai.
    public String getFormattedReasons() {
        if (reasons.isEmpty()) {
            return "Eligible - All underwriting checks passed";
        }
        return String.join(" | ", reasons);
    }

    // [Hinglish] Ye method EligibilityResult object ko readable String format me return karta hai.
    @Override
    public String toString() {
        return "EligibilityResult{" +
                "eligible=" + eligible +
                ", proposedEmi=" + proposedEmi +
                ", foirPercentage=" + foirPercentage +
                ", reasons=" + reasons +
                '}';
    }
}
