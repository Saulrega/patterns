package patterns.behavioral.visitor.example;

public interface Visitor {

    void visitRollerCoaster(RollerCoaster rollerCoaster);
    void visitHauntedHouse(HauntedHouse hauntedHouse);
    void visitFerrisWheel(FerrisWheel ferrisWheel);
}
