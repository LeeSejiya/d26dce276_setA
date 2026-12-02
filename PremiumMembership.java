package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name);
    }

    @Override
    public String type() { return "PREMIUM"; }
    @Override
    protected double monthlyFee() { return 2500; }
    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total = total - total * 0.10;
        }
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (frozDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                "Freeze limit exceeded: only " + (MAX_FREEZE_DAYS - frozDays)
                + " day(s) left");
        }
        frozDays += days;
    }

    @Override
    public int getFrozenDays() { return frozDays; }
}
