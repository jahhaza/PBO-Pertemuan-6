import java.util.HashMap;
import java.util.Map;

/**
 * Class SistemFRS dengan manajemen dosen lengkap
 */
public class SistemFRS {
    private InputReader reader;
    private FRSResponder responder;
    private Map<String, Mahasiswa> mahasiswaMap;
    private Map<String, Dosen> dosenMap;
    private Map<String, MataKuliah> mataKuliahMap;
    private Map<String, FRS> frsMap;
    private Mahasiswa currentMahasiswa;
    private FRS currentFRS;
    
    public SistemFRS() {
        reader = new InputReader();
        responder = new FRSResponder();
        mahasiswaMap = new HashMap<>();
        dosenMap = new HashMap<>();
        mataKuliahMap = new HashMap<>();
        frsMap = new HashMap<>();
        setupData();
    }
    
    private void setupData() {
        // Setup data dosen
        setupDosenData();
        
        // Setup data mahasiswa
        setupMahasiswaData();
        
        // Setup data mata kuliah dengan dosen pengampu
        setupMataKuliahData();
        
        // Buat FRS untuk setiap mahasiswa
        for (Mahasiswa mhs : mahasiswaMap.values()) {
            frsMap.put(mhs.getNrp(), new FRS(mhs));
        }
    }
    
    private void setupDosenData() {
        // Data dosen Teknik Informatika
        dosenMap.put("198001011", new Dosen("198001011", "Dr. Ahmad Wijaya, M.Kom", 
            "Computer Science", "ahmad.wijaya@campus.ac.id", "081234567890"));
        
        dosenMap.put("197502032", new Dosen("197502032", "Prof. Dr. Sari Dewi, M.T.", 
            "Artificial Intelligence", "sari.dewi@campus.ac.id", "081234567891"));
        
        dosenMap.put("198512123", new Dosen("198512123", "Dr. Rina Melati, M.Sc.", 
            "Mathematics", "rina.melati@campus.ac.id", "081234567892"));
        
        dosenMap.put("199003045", new Dosen("199003045", "Dian Pratama, M.Kom.", 
            "Software Engineering", "dian.pratama@campus.ac.id", "081234567893"));
        
        dosenMap.put("198805156", new Dosen("198805156", "Budi Santoso, M.T.", 
            "Computer Network", "budi.santoso@campus.ac.id", "081234567894"));
    }
    
    private void setupMahasiswaData() {
        mahasiswaMap.put("5025241019", new Mahasiswa("5025241019", "Jahhaza ANH", 3));
        mahasiswaMap.put("5025241001", new Mahasiswa("5025241001", "Budi Santoso", 2));
        mahasiswaMap.put("5025241002", new Mahasiswa("5025241002", "Siti Rahayu", 1));
    }
    
    private void setupMataKuliahData() {
        // Mata kuliah dengan dosen pengampu
        mataKuliahMap.put("EF234103", new MataKuliah("EF234103", "Aljabar Linier", 3, 1, 
            dosenMap.get("198512123"), "Senin 08.00-10.30"));
        
        mataKuliahMap.put("EF234101", new MataKuliah("EF234101", "Dasar Pemrograman", 4, 1, 
            dosenMap.get("198001011"), "Selasa 08.00-11.30"));
        
        mataKuliahMap.put("SM234201", new MataKuliah("SM234201", "Kalkulus 2", 3, 2, 
            dosenMap.get("198512123"), "Rabu 10.00-12.30"));
        
        mataKuliahMap.put("EF234201", new MataKuliah("EF234201", "Struktur Data", 4, 2, 
            dosenMap.get("198001011"), "Kamis 13.00-16.30"));
        
        mataKuliahMap.put("EF234302", new MataKuliah("EF234302", "Pemrograman Berorientasi Objek", 3, 3, 
            dosenMap.get("199003045"), "Jumat 08.00-10.30"));
        
        mataKuliahMap.put("EF234301", new MataKuliah("EF234301", "Pemrograman Web", 3, 3, 
            dosenMap.get("199003045"), "Senin 13.00-15.30"));
        
        mataKuliahMap.put("EF234303", new MataKuliah("EF234303", "Jaringan Komputer", 4, 3, 
            dosenMap.get("198805156"), "Selasa 13.00-16.30"));
        
        mataKuliahMap.put("EK234201", new MataKuliah("EK234201", "Konsep Kecerdasan Artifisial", 3, 3, 
            dosenMap.get("197502032"), "Rabu 08.00-10.30"));
    }
    
    public void run() {
        System.out.println("=== SISTEM FRS DENGAN MANAJEMEN DOSEN ===");
        System.out.println("By: Jahhaza ANH - 5025241019");
        
        while (true) {
            showMainMenu();
            String pilihan = reader.getInput();
            
            switch (pilihan) {
                case "1": login(); break;
                case "2": lihatMatkul(); break;
                case "3": kelolaFRS(); break;
                case "4": lihatDosen(); break;
                case "5": cariDosen(); break;
                case "6": tanyaBot(); break;
                case "7": 
                    System.out.println("Terima kasih!");
                    return;
                default:
                    System.out.println("Pilihan salah!");
            }
        }
    }
    
    private void showMainMenu() {
        System.out.println("\n=== MENU UTAMA ===");
        System.out.println("1. Login Mahasiswa");
        System.out.println("2. Lihat Mata Kuliah");
        System.out.println("3. Kelola FRS");
        System.out.println("4. Lihat Data Dosen");
        System.out.println("5. Cari Dosen");
        System.out.println("6. Tanya Bot FRS");
        System.out.println("7. Keluar");
        System.out.print("Pilih: ");
    }
    
    private void login() {
        System.out.println("\n--- LOGIN ---");
        String nrp = reader.getInput("Masukkan NRP: ");
        
        if (mahasiswaMap.containsKey(nrp)) {
            currentMahasiswa = mahasiswaMap.get(nrp);
            currentFRS = frsMap.get(nrp);
            System.out.println("Login berhasil! Welcome " + currentMahasiswa.getNama());
        } else {
            System.out.println("NRP tidak ditemukan!");
        }
        reader.waitForEnter();
    }
    
    private void lihatMatkul() {
        System.out.println("\n--- MATA KULIAH ---");
        
        for (int semester = 1; semester <= 3; semester++) {
            System.out.println("\nSemester " + semester + ":");
            boolean ada = false;
            
            for (MataKuliah mk : mataKuliahMap.values()) {
                if (mk.getSemester() == semester) {
                    mk.displayInfo();
                    System.out.println("------------------------");
                    ada = true;
                }
            }
            
            if (!ada) {
                System.out.println("Tidak ada mata kuliah");
            }
        }
        reader.waitForEnter();
    }
    
    private void kelolaFRS() {
        if (currentMahasiswa == null) {
            System.out.println("Login dulu!");
            reader.waitForEnter();
            return;
        }
        
        while (true) {
            System.out.println("\n--- KELOLA FRS - " + currentMahasiswa.getNama() + " ---");
            System.out.println("1. Lihat FRS");
            System.out.println("2. Tambah Mata Kuliah");
            System.out.println("3. Kembali");
            System.out.print("Pilih: ");
            
            String pilihan = reader.getInput();
            
            switch (pilihan) {
                case "1": 
                    currentFRS.displayFRS();
                    reader.waitForEnter();
                    break;
                case "2": 
                    tambahMatkul();
                    break;
                case "3": 
                    return;
                default:
                    System.out.println("Pilihan salah!");
            }
        }
    }
    
    private void tambahMatkul() {
        System.out.println("\n--- TAMBAH MATA KULIAH ---");
        
        // Tampilkan mata kuliah yang tersedia untuk semester mahasiswa
        System.out.println("Mata kuliah tersedia untuk semester " + currentMahasiswa.getSemester() + ":");
        boolean adaMatkul = false;
        for (MataKuliah mk : mataKuliahMap.values()) {
            if (mk.getSemester() <= currentMahasiswa.getSemester()) {
                mk.displayInfoSingkat();
                adaMatkul = true;
            }
        }
        
        if (!adaMatkul) {
            System.out.println("Tidak ada mata kuliah yang tersedia.");
            return;
        }
        
        String kode = reader.getInput("Masukkan kode mata kuliah: ");
        
        if (mataKuliahMap.containsKey(kode)) {
            MataKuliah mk = mataKuliahMap.get(kode);
            if (currentFRS.tambahMataKuliah(mk)) {
                System.out.println("Berhasil tambah " + mk.getNama());
            }
        } else {
            System.out.println("Kode tidak ditemukan!");
        }
        reader.waitForEnter();
    }
    
    private void lihatDosen() {
        System.out.println("\n=== DATA DOSEN TEKNIK INFORMATIKA ===");
        
        if (dosenMap.isEmpty()) {
            System.out.println("Belum ada data dosen.");
            reader.waitForEnter();
            return;
        }
        
        System.out.println("Total dosen: " + dosenMap.size());
        System.out.println("------------------------");
        
        int no = 1;
        for (Dosen dosen : dosenMap.values()) {
            System.out.println(no + ". " + dosen.getNama());
            System.out.println("   NIP: " + dosen.getNip());
            System.out.println("   Bidang: " + dosen.getBidangKeahlian());
            if (!dosen.getEmail().isEmpty()) {
                System.out.println("   Email: " + dosen.getEmail());
            }
            System.out.println("------------------------");
            no++;
        }
        reader.waitForEnter();
    }
    
    private void cariDosen() {
        System.out.println("\n=== CARI DOSEN ===");
        System.out.println("1. Cari berdasarkan nama");
        System.out.println("2. Cari berdasarkan bidang");
        System.out.println("3. Kembali");
        System.out.print("Pilih: ");
        
        String pilihan = reader.getInput();
        
        switch (pilihan) {
            case "1":
                cariDosenByNama();
                break;
            case "2":
                cariDosenByBidang();
                break;
            case "3":
                return;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }
    
    private void cariDosenByNama() {
        System.out.println("\n--- CARI BERDASARKAN NAMA ---");
        String nama = reader.getInput("Masukkan nama dosen: ").toLowerCase();
        
        System.out.println("\n🔍 HASIL PENCARIAN:");
        boolean found = false;
        
        for (Dosen dosen : dosenMap.values()) {
            if (dosen.getNama().toLowerCase().contains(nama)) {
                dosen.displayInfo();
                System.out.println("------------------------");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Dosen dengan nama '" + nama + "' tidak ditemukan.");
        }
        reader.waitForEnter();
    }
    
    private void cariDosenByBidang() {
        System.out.println("\n--- CARI BERDASARKAN BIDANG ---");
        String bidang = reader.getInput("Masukkan bidang keahlian: ").toLowerCase();
        
        System.out.println("\n🔍 HASIL PENCARIAN:");
        boolean found = false;
        
        for (Dosen dosen : dosenMap.values()) {
            if (dosen.getBidangKeahlian().toLowerCase().contains(bidang)) {
                dosen.displayInfoSingkat();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Tidak ada dosen dengan bidang '" + bidang + "'.");
        }
        reader.waitForEnter();
    }
    
    private void tanyaBot() {
        System.out.println("\n🤖 BOT BANTUAN FRS");
        System.out.println("Tanya apa saja tentang FRS (ketik 'exit' untuk keluar)");
        responder.showHelp();
        
        while (true) {
            System.out.print("\nAnda: ");
            String pertanyaan = reader.getInput();
            
            if (pertanyaan.equalsIgnoreCase("exit")) {
                break;
            }
            
            String jawaban = responder.getResponse(pertanyaan);
            System.out.println("Bot: " + jawaban);
        }
    }
    
    public static void main(String[] args) {
        SistemFRS sistem = new SistemFRS();
        sistem.run();
    }
}