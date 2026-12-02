package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays;

    public PremiumMembership(String name, int months) {
        super(name, months);
        this.frozenDays = 0;
    }

    public PremiumMembership(String name) {
        super(name);
        this.frozenDays = 0;
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total = total - (total * 0.10);
        }
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            int daysLeft = MAX_FREEZE_DAYS - frozenDays;
            throw new FreezeLimitException("Freeze limit exceeded: only " + daysLeft + " day(s) left");
        }
        frozenDays = frozenDays + days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
