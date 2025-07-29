package patterns.behavioral.chainResponsibility.permissions;

abstract class BaseApprover implements Approver {

    private Approver nextApprover;

    @Override
    public Approver setNext(Approver approver){
        this.nextApprover = approver;
        return this.nextApprover;
    }

    protected void next(int amount) {
        if (this.nextApprover != null) {
            this.nextApprover.approveRequest(amount);
            return;
        }

        System.out.println("Solicitud no pudo ser aprobada.");

    }
}
