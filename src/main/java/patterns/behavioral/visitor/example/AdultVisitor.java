package patterns.behavioral.visitor.example;

public class AdultVisitor implements Visitor {

    @Override
    public void visitRollerCoaster(RollerCoaster rollerCoaster) {
        System.out.println("Adulto en montaña rusa: Precio con descuento de $" + rollerCoaster.getPrice());
    }

    @Override
    public void visitHauntedHouse(HauntedHouse hauntedHouse) {
        System.out.println("Adulto en casa de terror: Precio con descuento de $" + hauntedHouse.getPrice());
    }

    @Override
    public void visitFerrisWheel(FerrisWheel ferrisWheel) {
        System.out.println("Adulto en rueda de la fortuna: Precio con descuento de $" + ferrisWheel.getPrice());

    }
}
