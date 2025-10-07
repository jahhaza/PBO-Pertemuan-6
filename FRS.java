import java.util.ArrayList;
import java.util.List;

public class FRS {
    private Mahasiswa mahasiswa;
    private List<MataKuliah> mataKuliahDiambil;
    
    public FRS(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        this.mataKuliahDiambil = new ArrayList<>();
    }
    
    public boolean tambahMataKuliah(MataKuliah mk) {
        // Cek apakah sudah ada
        for (MataKuliah existing : mataKuliahDiambil) {
            if (existing.getKode().equals(mk.getKode())) {
                System.out.println("Mata kuliah sudah ada!");
                return false;
            }
        }
        
        // Cek semester
        if (mk.getSemester() > mahasiswa.getSemester()) {
            System.out.println("Tidak bisa ambil mata kuliah semester " + mk.getSemester());
            return false;
        }
        
        mataKuliahDiambil.add(mk);
        mahasiswa.getMataKuliahDiambil().add(mk.getKode());
        return true;
    }
    
    public void displayFRS() {
        System.out.println("\n=== FRS ===");
        mahasiswa.displayInfo();
        System.out.println("\nMata Kuliah:");
        
        if (mataKuliahDiambil.isEmpty()) {
            System.out.println("Belum ada mata kuliah");
        } else {
            int totalSKS = 0;
            for (int i = 0; i < mataKuliahDiambil.size(); i++) {
                MataKuliah mk = mataKuliahDiambil.get(i);
                System.out.println((i+1) + ". " + mk.getKode() + " - " + mk.getNama() + " (" + mk.getSks() + " SKS)");
                totalSKS += mk.getSks();
            }
            System.out.println("Total SKS: " + totalSKS);
        }
    }
}