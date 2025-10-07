import java.util.ArrayList;
import java.util.List;

public class Mahasiswa {
    private String nrp;
    private String nama;
    private int semester;
    private List<String> mataKuliahDiambil;
    
    public Mahasiswa(String nrp, String nama, int semester) {
        this.nrp = nrp;
        this.nama = nama;
        this.semester = semester;
        this.mataKuliahDiambil = new ArrayList<>();
    }
    
    public String getNrp() { return nrp; }
    public String getNama() { return nama; }
    public int getSemester() { return semester; }
    public List<String> getMataKuliahDiambil() { return mataKuliahDiambil; }
    
    public void displayInfo() {
        System.out.println("NRP: " + nrp + " | Nama: " + nama + " | Semester: " + semester);
    }
}