package ecobytetracker;

// Konsep Inheritance (Child Class dari FasilitasIT)
public class PusatData extends FasilitasIT {
    private double faktorEfisiensiServer; // PUE (Power Usage Effectiveness)

    // Constructor dengan super()
    public PusatData(String namaFasilitas, double konsumsiEnergiPerJam, double faktorEfisiensiServer) {
        super(namaFasilitas, konsumsiEnergiPerJam);
        this.faktorEfisiensiServer = faktorEfisiensiServer;
    }

    // Overriding Method (Polymorphism)
    @Override
    public double hitungEmisi(double durasiJam) {
        // Perhitungan emisi pusat data melibatkan faktor efisiensi PUE tambahan
        return durasiJam * getKonsumsiEnergiPerJam() * faktorEfisiensiServer * 0.411;
    }
    
    // Accessor tambahan
    public double getFaktorEfisiensiServer() {
        return faktorEfisiensiServer;
    }
}