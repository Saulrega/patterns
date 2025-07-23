package patterns.behavioral.bytecode;

import java.util.Stack;

public interface Instruction {
    void execute(Stack<Integer> stack);
}

