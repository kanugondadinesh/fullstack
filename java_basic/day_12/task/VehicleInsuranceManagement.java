abstract class Insurance {
    private int policyNumber;
    private String holderName;
    private double coverageAmount;
    public Insurance(int policyNumber, String holderName, double coverageAmount) {
        this.policyNumber = policyNumber;
        this.holderName = holderName;
        this.coverageAmount = coverageAmount;
    }
    public int getPolicyNumber() { return policyNumber; }
    public String getHolderName() { return holderName; }
    public double getCoverageAmount() { return coverageAmount; }
    public abstract double calculatePremium();
    public void displayReport() {
        System.out.println("Policy #" + policyNumber + " | Holder: " + holderName + " | Coverage: Rs." + coverageAmount + " | Annual Premium: Rs." + calculatePremium());
    }
}
class CarInsurance extends Insurance {
    private int vehicleAge;
    public CarInsurance(int policyNumber, String holderName, double coverageAmount, int vehicleAge) {
        super(policyNumber, holderName, coverageAmount);
        this.vehicleAge = vehicleAge;
    }
    public int getVehicleAge() { return vehicleAge; }
    @Override
    public double calculatePremium() {
        return (getCoverageAmount() * 0.03) + (vehicleAge * 500);
    }
}
class BikeInsurance extends Insurance {
    private int engineCC;
    public BikeInsurance(int policyNumber, String holderName, double coverageAmount, int engineCC) {
        super(policyNumber, holderName, coverageAmount);
        this.engineCC = engineCC;
    }
    public int getEngineCC() { return engineCC; }
    @Override
    public double calculatePremium() {
        double ccCharge = (engineCC > 150) ? 1200 : 600;
        return (getCoverageAmount() * 0.02) + ccCharge;
    }
}
class HealthInsurance extends Insurance {
    private int holderAge;
    public HealthInsurance(int policyNumber, String holderName, double coverageAmount, int holderAge) {
        super(policyNumber, holderName, coverageAmount);
        this.holderAge = holderAge;
    }
    public int getHolderAge() { return holderAge; }
    @Override
    public double calculatePremium() {
        double ageFactor = (holderAge >= 45) ? 2500 : 1000;
        return (getCoverageAmount() * 0.04) + ageFactor;
    }
}
public class VehicleInsuranceManagement {
    public static void main(String[] args) {
        Insurance i1 = new CarInsurance(1001, "Dinesh", 600000, 2);
        Insurance i2 = new BikeInsurance(1002, "Arjun", 120000, 160);
        Insurance i3 = new HealthInsurance(1003, "Kiran", 500000, 50);
        System.out.println("--- Insurance Premium Reports ---");
        i1.displayReport();
        i2.displayReport();
        i3.displayReport();
    }
}