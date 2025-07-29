package patterns.behavioral.chainResponsibility.permissions;

public class Manager extends BaseApprover {

    @Override
    public void approveRequest(int amount) {
        if (amount <= 5000){
            System.out.println("Compra aprovada por el manager");
            return;
        }

        System.out.println("Monto demasiado alto para ser aprovado por el manager, se escala");
        this.next(amount);
    }
}
