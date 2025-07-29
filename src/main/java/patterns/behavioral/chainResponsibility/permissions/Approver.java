package patterns.behavioral.chainResponsibility.permissions;

public interface Approver {

    public Approver setNext(Approver approver);
    public void approveRequest(int amount);
}
