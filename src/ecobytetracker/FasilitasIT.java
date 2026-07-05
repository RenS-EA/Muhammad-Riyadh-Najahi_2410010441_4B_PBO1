package ecobytetracker;

//Encapsulation & Inheritance
public class FasilitasIT {
    private String namaFasilitas;
    private double konsumsiEnergiPerJam;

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

    // Metode Polymorphism awal
    public double hitungEmisi(double durasiJam) {
        return durasiJam * konsumsiEnergiPerJam * 0.411;
    }
}