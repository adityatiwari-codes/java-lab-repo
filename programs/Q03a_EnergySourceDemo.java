abstract class EnergySource {
    protected String sourceId;
    protected String sourceName;
    protected double energyGenerated; // in kWh

    public EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    public abstract double calculateEfficiency();

    public void displayDetails() {
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.printf("Energy Generated : %.2f kWh%n", energyGenerated);
        System.out.printf("Efficiency       : %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    public SolarEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    public WindEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class Q03a_EnergySourceDemo {
    public static void main(String[] args) {
        // Dynamic method dispatch using EnergySource reference
        EnergySource source;

        source = new SolarEnergy("SOL-01", "Rooftop Solar Plant", 3750.0);
        System.out.println("--- Solar Energy Source ---");
        source.displayDetails();

        source = new WindEnergy("WND-02", "Coastal Wind Farm", 6200.0);
        System.out.println("\n--- Wind Energy Source ---");
        source.displayDetails();
    }
}
