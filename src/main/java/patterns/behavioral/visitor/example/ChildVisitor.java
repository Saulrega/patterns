package patterns.behavioral.visitor.example;

public class ChildVisitor implements Visitor{

    @Override
    public void visitRollerCoaster(RollerCoaster rollerCoaster) {
        System.out.println("Niño en montaña rusa: Precio con descuento de $" + rollerCoaster.getPrice() * .5);
    }

    @Override
    public void visitHauntedHouse(HauntedHouse hauntedHouse) {
        System.out.println("Niño en casa de terror: Precio con descuento de $" + hauntedHouse.getPrice() * .7);
    }

    @Override
    public void visitFerrisWheel(FerrisWheel ferrisWheel) {
        System.out.println("Niño en rueda de la fortuna: Precio con descuento de $" + ferrisWheel.getPrice() * .6);

    }
}
