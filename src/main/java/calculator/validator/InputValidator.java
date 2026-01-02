package calculator.validator;

public class InputValidator {

    public void validateInput(String input) {

    }

    public void validateNumber(int number) {
        validatePositiveNumber(number);
    }

    public void validateCustomDelimiter(String customDelimiter) {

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
}
