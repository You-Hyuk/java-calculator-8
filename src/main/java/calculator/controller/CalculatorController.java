package calculator.controller;

import calculator.domain.Calculator;
import calculator.service.InputParser;
import calculator.view.InputView;
import java.util.List;

public class CalculatorController {

    private final InputView inputView = new InputView();
    private final InputParser inputParser = new InputParser();

    public void run() {
        inputView.printInputMessage();
        String input = inputView.readInput();
        List<Integer> numbers = inputParser.parseInput(input);
        Calculator calculator = new Calculator(numbers);
        System.out.println(calculator.sum());
    }
}
