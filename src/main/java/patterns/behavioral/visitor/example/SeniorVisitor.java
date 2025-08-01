package patterns.behavioral.visitor.example;

public class SeniorVisitor implements Visitor {

    @Override
    public void visitRollerCoaster(RollerCoaster rollerCoaster) {
        System.out.println("Adulto mayor en montaña rusa: Precio con descuento de $" + rollerCoaster.getPrice()*.85);
    }

    @Override
    public void visitHauntedHouse(HauntedHouse hauntedHouse) {
        System.out.println("Adulto mayor en casa de terror: Precio con descuento de $" + hauntedHouse.getPrice()*.85);
    }

    @Override
    public void visitFerrisWheel(FerrisWheel ferrisWheel) {
        System.out.println("Adulto mayor en rueda de la fortuna: Precio con descuento de $" + ferrisWheel.getPrice() *.85);
    }
}
