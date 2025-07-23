package patterns.behavioral.bytecode;

public class App {
    public static void main(String[] args) {
        Interpreter interpreter = new Interpreter();

        // Simula: PUSH 2, PUSH 3, ADD, PRINT → resultado: 5
        BytecodeProgram program = new BytecodeProgram();
        interpreter.push(2);
        interpreter.push(3);
        program.addInstruction(new AddInstruction());
        program.addInstruction(new PrintInstruction());

        interpreter.loadProgram(program);
    }
}

