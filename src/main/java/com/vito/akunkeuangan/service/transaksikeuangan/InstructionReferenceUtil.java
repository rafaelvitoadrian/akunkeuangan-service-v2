package com.vito.akunkeuangan.service.transaksikeuangan;

public class InstructionReferenceUtil {
    private static final int MAX_INSTRUCTION_REF_LENGTH = 35;

    private InstructionReferenceUtil() {
    }

    public static final String createInstructionReference(String instructionReference, String suffix) {
        String newInstructionReference = instructionReference + suffix;
        if (newInstructionReference.length() > 35) {
            int charactersToCut = newInstructionReference.length() - 35;
            if (charactersToCut > instructionReference.length()) {
                return createInstructionReference(suffix, "");
            }

            String var10000 = instructionReference.substring(0, instructionReference.length() - charactersToCut);
            newInstructionReference = var10000 + suffix;
        }

        return newInstructionReference;
    }
}
