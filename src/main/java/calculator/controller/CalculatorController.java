package calculator.controller;

import calculator.service.InputParser;
import calculator.view.InputView;

public class CalculatorController {

    private final InputView inputView = new InputView();
    private final InputParser inputParser = new InputParser();

    public void run() {
        inputView.printInputMessage();
        String input = inputView.readInput();
        System.out.println(inputParser.parseInput(input));
    }
}
