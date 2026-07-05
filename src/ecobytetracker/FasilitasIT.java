package ecobytetracker;

// Konsep Encapsulation & Inheritance (Parent Class)
public class FasilitasIT {
    private String namaFasilitas;
    private double konsumsiEnergiPerJam; // dalam kWh

    // Constructor
    public FasilitasIT(String namaFasilitas, double konsumsiEnergiPerJam) {
        this.namaFasilitas = namaFasilitas;
        this.konsumsiEnergiPerJam = konsumsiEnergiPerJam;
    }

    // Mutator (Setter)
    public void setNamaFasilitas(String namaFasilitas) {
        this.namaFasilitas = namaFasilitas;
    }

    public void setKonsumsiEnergiPerJam(double konsumsiEnergiPerJam) {
        this.konsumsiEnergiPerJam = konsumsiEnergiPerJam;
    }

    // Accessor (Getter)
    public String getNamaFasilitas() {
        return namaFasilitas;
    }

    public double getKonsumsiEnergiPerJam() {
        return konsumsiEnergiPerJam;
    }

    // Metode Polymorphism awal (akan di-override)
    public double hitungEmisi(double durasiJam) {
        // Asumsi dasar: 1 kWh = 0.411 kg CO2
        return durasiJam * konsumsiEnergiPerJam * 0.411;
    }
}