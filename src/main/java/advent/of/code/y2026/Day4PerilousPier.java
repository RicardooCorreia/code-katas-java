package advent.of.code.y2026;

import static java.util.Arrays.stream;

public class Day4PerilousPier {

    public int minimumInstructions(String barcodes) {

        return stream(barcodes.split(System.lineSeparator()))
                .mapToInt(this::minimumInstructionsForBarcode)
                .sum();
    }

    public int minimumInstructionsForBarcode(String barcode) {

        for (int instructionLength = 1; instructionLength < barcode.length(); instructionLength++) {
            String instruction = barcode.substring(0, instructionLength);
            boolean breaks = false;
            for (int i = instructionLength; i < barcode.length() && !breaks; i += instructionLength) {
                String nextInstruction = barcode.substring(i, Math.min(i + instructionLength, barcode.length()));
                switch (compareAndClarify(instruction, nextInstruction)) {
                    case ComparationResult.Match match -> instruction = match.improvedInstruction();
                    case ComparationResult.NonMatch _ -> breaks = true;
                }
            }
            if (!breaks) {
                return instructionLength;
            }
        }
        return barcode.length();
    }

    private static ComparationResult compareAndClarify(String instruction, String nextInstruction) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < nextInstruction.length(); i++) {

            char instructionChar = instruction.charAt(i);
            char nextInstructionChar = nextInstruction.charAt(i);
            if (instructionChar == '?' && nextInstructionChar != '?') {
                builder.append(nextInstructionChar);
            } else if (instructionChar != '?' && nextInstructionChar != '?' && instructionChar != nextInstructionChar) {
                return new ComparationResult.NonMatch();
            } else {
                builder.append(instructionChar);
            }
        }
        return new ComparationResult.Match(builder.toString());
    }

    sealed interface ComparationResult permits ComparationResult.Match, ComparationResult.NonMatch {
        boolean matches();

        record Match(String improvedInstruction) implements ComparationResult {
            @Override
            public boolean matches() {
                return true;
            }
        }

        record NonMatch() implements ComparationResult {
            @Override
            public boolean matches() {
                return false;
            }
        }
    }
}
