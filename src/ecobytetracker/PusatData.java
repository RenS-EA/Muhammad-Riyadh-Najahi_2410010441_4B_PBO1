package ecobytetracker;

// Inheritance
public class PusatData extends FasilitasIT {
    private double faktorEfisiensiServer;

    // Constructor dengan super()
    public PusatData(String namaFasilitas, double konsumsiEnergiPerJam, double faktorEfisiensiServer) {
        super(namaFasilitas, konsumsiEnergiPerJam);
        this.faktorEfisiensiServer = faktorEfisiensiServer;
    }

    // Overriding Method (Polymorphism)
    @Override
    public double hitungEmisi(double durasiJam) {
        return durasiJam * getKonsumsiEnergiPerJam() * faktorEfisiensiServer * 0.411;
    }
    
    // Accessor tambahan
    public double getFaktorEfisiensiServer() {
        return faktorEfisiensiServer;
    }
}