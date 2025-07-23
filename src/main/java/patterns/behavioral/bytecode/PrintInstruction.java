package patterns.behavioral.bytecode;

import java.util.Stack;

public class PrintInstruction implements Instruction {
    @Override
    public void execute(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            System.out.println("PRINT: " + stack.pop());
        } else {
            System.out.println("PRINT: [stack vacía]");
        }
    }
}

