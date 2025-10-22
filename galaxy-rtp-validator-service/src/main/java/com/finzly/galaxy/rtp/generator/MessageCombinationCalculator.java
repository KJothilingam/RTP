package com.finzly.galaxy.rtp.generator;

import java.math.BigInteger;
import org.springframework.stereotype.Component;

/**
 * Calculate total unique message combinations using the corrected formula:
 * N = Π(Choice Group Permutations) × Π(Optional Field Choices)
 */
@Component
public class MessageCombinationCalculator {

    // Choice Groups identified from the structure
    private static final int AGENT_ID_CHOICE_GROUPS = 8; // 8 agents with BICFI OR ClrSysMmbId
    private static final int ACCOUNT_ID_CHOICE_GROUPS = 10; // 10 accounts with IBAN OR Othr
    private static final int PARTY_ID_CHOICE_GROUPS = 4; // 4 parties with OrgId OR PrvtId
    private static final int PURPOSE_CHOICE_GROUPS = 1; // 1 purpose with Cd OR Prtry
    private static final int DOC_TYPE_CHOICE_GROUPS = 1; // 1 document type with Cd OR Prtry

    // Optional fields count (approximately 50)
    private static final int OPTIONAL_FIELDS_COUNT = 50;

    /**
     * Calculate total unique message combinations
     * P_Choices = 2^8 × 2^10 × 2^4 × 2^1 × 2^1 = 2^24
     * P_Optional = 2^50
     * N = P_Choices × P_Optional = 2^24 × 2^50 = 2^74
     */
    public BigInteger calculateMaxCombinations() {
        // Choice Group Permutations: 2^24
        BigInteger choiceGroupPermutations = BigInteger.valueOf(2).pow(24);

        // Optional Field Choices: 2^50
        BigInteger optionalFieldChoices = BigInteger.valueOf(2).pow(OPTIONAL_FIELDS_COUNT);

        // Total combinations: 2^24 × 2^50 = 2^74
        return choiceGroupPermutations.multiply(optionalFieldChoices);
    }

    /**
     * Calculate combinations for Choice Groups only (for testing)
     * P_Choices = 2^24 = 16,777,216
     */
    public BigInteger calculateChoiceGroupCombinations() {
        return BigInteger.valueOf(2).pow(24);
    }

    /**
     * Calculate practical combinations for testing
     * Limited to Choice Groups for manageable file count
     */
    public int getPracticalMaxCombinations() {
        return (int) Math.pow(2, 24); // 16,777,216
    }

    /**
     * Get the formula used for calculation
     */
    public String getFormula() {
        return "N = 2^24 × 2^50 = 2^74 (theoretical) | N = 2^24 = 16,777,216 (practical)";
    }

    /**
     * Get breakdown of choice groups
     */
    public String getChoiceGroupBreakdown() {
        return String.format(
                "Agent ID Groups: %d (BICFI OR ClrSysMmbId)\n" +
                        "Account ID Groups: %d (IBAN OR Othr)\n" +
                        "Party ID Groups: %d (OrgId OR PrvtId)\n" +
                        "Purpose Groups: %d (Cd OR Prtry)\n" +
                        "Document Type Groups: %d (Cd OR Prtry)\n" +
                        "Total Choice Groups: %d",
                AGENT_ID_CHOICE_GROUPS,
                ACCOUNT_ID_CHOICE_GROUPS,
                PARTY_ID_CHOICE_GROUPS,
                PURPOSE_CHOICE_GROUPS,
                DOC_TYPE_CHOICE_GROUPS,
                AGENT_ID_CHOICE_GROUPS + ACCOUNT_ID_CHOICE_GROUPS + PARTY_ID_CHOICE_GROUPS + PURPOSE_CHOICE_GROUPS
                        + DOC_TYPE_CHOICE_GROUPS);
    }
}
