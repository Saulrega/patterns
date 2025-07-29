package patterns.behavioral.chainResponsibility.permissions;

public class Director extends BaseApprover {

    @Override
    public void approveRequest(int amount) {
        System.out.println("Compra aprovada por el Director");
    }
}
