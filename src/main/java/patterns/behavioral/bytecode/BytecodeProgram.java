package patterns.behavioral.bytecode;

import java.util.ArrayList;
import java.util.List;

public class BytecodeProgram {
    private final List<Instruction> instrucciones = new ArrayList<>();

    public void addInstruction(Instruction instr) {
        instrucciones.add(instr);
    }

    public List<Instruction> getInstructions() {
        return instrucciones;
    }
}
