public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private Dosen dosenPengampu;
    private String jadwal;
    
    public MataKuliah(String kode, String nama, int sks, int semester, 
                     Dosen dosenPengampu, String jadwal) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.dosenPengampu = dosenPengampu;
        this.jadwal = jadwal;
    }
    
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public int getSks() { return sks; }
    public int getSemester() { return semester; }
    public Dosen getDosenPengampu() { return dosenPengampu; }
    public String getJadwal() { return jadwal; }
    
    public void displayInfo() {
        System.out.println(kode + " - " + nama + " (" + sks + " SKS)");
        System.out.println("Dosen: " + dosenPengampu.getNama());
        System.out.println("Jadwal: " + jadwal);
        System.out.println("Semester: " + semester);
    }
    
    public void displayInfoSingkat() {
        System.out.println(kode + " - " + nama + " (" + sks + " SKS) - " + 
                          dosenPengampu.getNama() + " - " + jadwal);
    }
}