package calculator.validator;

import java.util.List;

public class InputValidator {

    public void validateInput(String input, List<String> delimiters) {
        validateEndsWithDelimiter(input, delimiters);
    }

    public void validateNumber(int number) {
        validatePositiveNumber(number);
    }

    public void validateCustomDelimiter(String customDelimiter) {
        validateCustomDelimiterLength(customDelimiter);
        validateCustomDelimiterFormat(customDelimiter);
    }

    public int validateInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException();
        }
    }

    private void validatePositiveNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException();
        }
    }

    private void validateEndsWithDelimiter(String input, List<String> delimiters) {
        for (String delimiter : delimiters) {
            if (input.endsWith(delimiter)) {
                throw new IllegalArgumentException();
            }
        }
    }

    private void validateCustomDelimiterLength(String customDelimiter) {
        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException();
        }
    }

    private void validateCustomDelimiterFormat(String customDelimiter) {
        if (customDelimiter.chars().allMatch(Character::isLetterOrDigit)) {
            throw new IllegalArgumentException();
        }
    }
}
