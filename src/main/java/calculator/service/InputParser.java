package calculator.service;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    private static final String DEFAULT_DELIMITER = ",";
    private List<String> replaceDelimiters = List.of(":");

    public List<Integer> parseInput(String input) {
        List<Integer> result = new ArrayList<>();

        for (String replaceDelimiter : replaceDelimiters) {
            input.replace(replaceDelimiter, DEFAULT_DELIMITER);
        }

        String[] tokens = input.split(DEFAULT_DELIMITER);

        for (String token : tokens) {
            result.add(Integer.parseInt(token));
        }

        return result;
    }
}
