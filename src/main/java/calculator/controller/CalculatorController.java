package calculator.controller;

import calculator.domain.Calculator;
import calculator.service.InputParser;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculatorController {

    private final InputView inputView = new InputView();
    private final InputParser inputParser = new InputParser();
    private final OutputView outputView = new OutputView();

    public void run() {
        inputView.printInputMessage();
        String input = inputView.readInput();
        List<Integer> numbers = inputParser.parseInput(input);
        Calculator calculator = new Calculator(numbers);
        outputView.printOutputMessage(calculator.sum());
    }
}
