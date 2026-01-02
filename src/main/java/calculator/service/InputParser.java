package calculator.service;

import calculator.validator.InputValidator;
import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final String DEFAULT_DELIMITER = ",";
    private static final String SUB_DELIMITER = ":";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    private InputValidator inputValidator = new InputValidator();

    public List<Integer> parseInput(String input) {
        List<Integer> result = new ArrayList<>();
        List<String> delimiters = new ArrayList<>(List.of(DEFAULT_DELIMITER, SUB_DELIMITER));

        input = addCustomDelimiter(input, delimiters);

        inputValidator.validateInput(input, delimiters);

        for (String delimiter : delimiters) {
            input = input.replace(delimiter, DEFAULT_DELIMITER);
        }

        String[] tokens = input.split(DEFAULT_DELIMITER);

        for (String token : tokens) {
            int number = inputValidator.validateInteger(token);
            inputValidator.validateNumber(number);
            result.add(number);
        }

        return result;
    }

    private String addCustomDelimiter(String input, List<String> delimiters) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX) && input.contains(CUSTOM_DELIMITER_SUFFIX)) {
            int startIndex = input.indexOf(CUSTOM_DELIMITER_PREFIX);
            int endIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);

            String customDelimiter = input.substring(startIndex + CUSTOM_DELIMITER_PREFIX.length(), endIndex);
            inputValidator.validateCustomDelimiter(customDelimiter);
            delimiters.add(customDelimiter);
            return input.substring(endIndex + CUSTOM_DELIMITER_SUFFIX.length());
        }

        return input;
    }
}
