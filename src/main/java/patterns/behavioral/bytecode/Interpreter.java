package patterns.behavioral.bytecode;

import java.util.List;
import java.util.Stack;

public class Interpreter {
    private final Stack<Integer> stack = new Stack<>();

    public void loadProgram(BytecodeProgram program) {
        for (Instruction instr : program.getInstructions()) {
            instr.execute(stack);
        }
    }

    public void push(int value) {
        stack.push(value);
    }
}
