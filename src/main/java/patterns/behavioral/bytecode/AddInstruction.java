package patterns.behavioral.bytecode;

import java.util.Stack;

public class AddInstruction implements Instruction {
    @Override
    public void execute(Stack<Integer> stack) {
        if (stack.size() >= 2) {
            int b = stack.pop();
            int a = stack.pop();
            stack.push(a + b);
        } else {
            throw new IllegalStateException("ADD requiere al menos dos operandos");
        }
    }
}
