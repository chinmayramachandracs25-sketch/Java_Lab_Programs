abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println(sourceId);
        System.out.println( sourceName);
        System.out.println( energyGenerated);
        System.out.println( calculateEfficiency() + "%");
        System.out.println();
    }
}

class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Main {
    public static void main(String[] args) {

        EnergySource e1;
        EnergySource e2;

        e1 = new SolarEnergy(101, "Solar Energy", 4000);
        e1.display();

        e2 = new WindEnergy(102, "Wind Energy", 6000);
        e2.display();
    }
}
