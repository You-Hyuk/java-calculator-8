package calculator.controller;

import calculator.view.InputView;

public class CalculatorController {

    private final InputView inputView = new InputView();

    public void run() {
        inputView.printInputMessage();
        String input = inputView.readInput();
        System.out.println(input);
    }
}
