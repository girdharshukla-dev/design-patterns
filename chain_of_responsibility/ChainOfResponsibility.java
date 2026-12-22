package chain_of_responsibility;

abstract class Approver {
    private Approver next;
    private final int limit;

    public Approver(int limit) {
        this.limit = limit;
    }

    Approver setApprover(Approver approver) {
        this.next = approver;
        return next;
    }

    void approve(int amount) {
        if (amount <= limit)
            System.out.println(getClass().getSimpleName() + " approved");
        else if (this.next != null)
            next.approve(amount);
        else
            System.out.println("Rejected");
    }
}

class TeamLead extends Approver {

    public TeamLead(int limit) {
        super(limit);
    }
}

class Manager extends Approver {

    public Manager(int limit) {
        super(limit);
    }
}

public class ChainOfResponsibility {

}
