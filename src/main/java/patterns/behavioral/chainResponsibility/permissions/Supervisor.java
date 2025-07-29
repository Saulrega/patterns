package patterns.behavioral.chainResponsibility.permissions;

public class Supervisor extends BaseApprover{

    @Override
    public void approveRequest(int amount) {
        if (amount <= 1000){
            System.out.println("Compra aprovada por el supervisor");
            return;
        }

        System.out.println("Monto demasiado alto para ser aprovado por supervisor, se escala");
        this.next(amount);
    }
}
