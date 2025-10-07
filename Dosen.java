/**
 * Class Dosen - merepresentasikan data dosen pengampu mata kuliah
 * @author Jahhaza Assiqooyah Nurul Hidayah
 * @version 1.0
 */
public class Dosen {
    // Atribut kelas
    private final String nip;
    private String nama;
    private String bidangKeahlian;
    private String email;
    private String noTelepon;
    
    // Konstanta
    public static final String DEFAULT_BIDANG = "Ilmu Komputer";
    public static final int MAX_LOAD_SKS = 12;
    
    /**
     * Constructor utama untuk Dosen
     * @param nip Nomor Induk Pegawai
     * @param nama Nama lengkap dosen
     * @param bidangKeahlian Bidang keahlian dosen
     */
    public Dosen(String nip, String nama, String bidangKeahlian) {
        this.nip = nip;
        this.nama = nama;
        this.bidangKeahlian = bidangKeahlian;
        this.email = "";
        this.noTelepon = "";
    }
    
    /**
     * Constructor dengan semua parameter
     * @param nip Nomor Induk Pegawai
     * @param nama Nama lengkap dosen
     * @param bidangKeahlian Bidang keahlian dosen
     * @param email Email dosen
     * @param noTelepon Nomor telepon dosen
     */
    public Dosen(String nip, String nama, String bidangKeahlian, String email, String noTelepon) {
        this.nip = nip;
        this.nama = nama;
        this.bidangKeahlian = bidangKeahlian;
        this.email = email;
        this.noTelepon = noTelepon;
    }
    
    // ==================== GETTER METHODS ====================
    
    /**
     * @return NIP dosen
     */
    public String getNip() {
        return nip;
    }
    
    /**
     * @return Nama dosen
     */
    public String getNama() {
        return nama;
    }
    
    /**
     * @return Bidang keahlian dosen
     */
    public String getBidangKeahlian() {
        return bidangKeahlian;
    }
    
    /**
     * @return Email dosen
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * @return Nomor telepon dosen
     */
    public String getNoTelepon() {
        return noTelepon;
    }
    
    // ==================== SETTER METHODS ====================
    
    /**
     * Mengatur nama dosen
     * @param nama Nama baru
     */
    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        }
    }
    
    /**
     * Mengatur bidang keahlian dosen
     * @param bidangKeahlian Bidang keahlian baru
     */
    public void setBidangKeahlian(String bidangKeahlian) {
        if (bidangKeahlian != null && !bidangKeahlian.trim().isEmpty()) {
            this.bidangKeahlian = bidangKeahlian.trim();
        }
    }
    
    /**
     * Mengatur email dosen dengan validasi sederhana
     * @param email Email baru
     */
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email.trim();
        } else {
            System.out.println("Format email tidak valid!");
        }
    }
    
    /**
     * Mengatur nomor telepon dosen
     * @param noTelepon Nomor telepon baru
     */
    public void setNoTelepon(String noTelepon) {
        if (noTelepon != null) {
            this.noTelepon = noTelepon.trim();
        }
    }
    
    // ==================== BUSINESS METHODS ====================
    
    /**
     * Memeriksa apakah dosen available untuk mengampu mata kuliah tertentu
     * @param bidangMataKuliah Bidang mata kuliah yang akan diampu
     * @return true jika sesuai dengan keahlian
     */
    public boolean isAvailableForCourse(String bidangMataKuliah) {
        return this.bidangKeahlian.equalsIgnoreCase(bidangMataKuliah) ||
               this.bidangKeahlian.contains(bidangMataKuliah) ||
               bidangMataKuliah.contains(this.bidangKeahlian);
    }
    
    /**
     * Memeriksa apakah beban mengajar masih dalam batas
     * @param currentLoad SKS yang sedang diampu
     * @param additionalLoad SKS tambahan
     * @return true jika masih dalam batas maksimal
     */
    public boolean canTakeMoreLoad(int currentLoad, int additionalLoad) {
        return (currentLoad + additionalLoad) <= MAX_LOAD_SKS;
    }
    
    /**
     * Mendapatkan gelar dari nama dosen
     * @return Gelar yang terdeteksi atau string kosong
     */
    public String extractGelar() {
        if (nama.contains("Dr.")) return "Dr.";
        if (nama.contains("Prof.")) return "Prof.";
        if (nama.contains("M.Kom")) return "M.Kom";
        if (nama.contains("M.T.")) return "M.T.";
        if (nama.contains("M.Sc.")) return "M.Sc.";
        return "";
    }
    
    /**
     * Mendapatkan nama tanpa gelar
     * @return Nama tanpa gelar
     */
    public String getNamaTanpaGelar() {
        String namaTanpaGelar = nama;
        String[] gelar = {"Dr.", "Prof.", "M.Kom", "M.T.", "M.Sc."};
        for (String g : gelar) {
            namaTanpaGelar = namaTanpaGelar.replace(g, "").trim();
        }
        return namaTanpaGelar;
    }
    
    // ==================== DISPLAY METHODS ====================
    
    /**
     * Menampilkan informasi lengkap dosen
     */
    public void displayInfo() {
        System.out.println("📋 INFORMASI DOSEN");
        System.out.println("┌────────────────────────────────────────┐");
        System.out.printf("│ %-15s: %-20s │\n", "NIP", nip);
        System.out.printf("│ %-15s: %-20s │\n", "Nama", nama);
        System.out.printf("│ %-15s: %-20s │\n", "Bidang", bidangKeahlian);
        if (!email.isEmpty()) {
            System.out.printf("│ %-15s: %-20s │\n", "Email", email);
        }
        if (!noTelepon.isEmpty()) {
            System.out.printf("│ %-15s: %-20s │\n", "Telepon", noTelepon);
        }
        System.out.println("└────────────────────────────────────────┘");
    }
    
    /**
     * Menampilkan informasi singkat dosen
     */
    public void displayInfoSingkat() {
        System.out.println("👨‍🏫 " + nama + " (" + bidangKeahlian + ")");
    }
    
    /**
     * Menampilkan informasi untuk daftar pengampu
     */
    public void displayInfoPengampu() {
        System.out.println("   • " + nama + " - " + bidangKeahlian);
    }
    
    // ==================== VALIDATION METHODS ====================
    
    /**
     * Memvalidasi NIP
     * @param nip NIP yang akan divalidasi
     * @return true jika NIP valid
     */
    public static boolean isValidNIP(String nip) {
        return nip != null && nip.matches("\\d{9,18}");
    }
    
    /**
     * Memvalidasi email
     * @param email Email yang akan divalidasi
     * @return true jika email valid
     */
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    // ==================== OVERRIDE METHODS ====================
    
    /**
     * Representasi string dari objek Dosen
     * @return String representasi
     */
    @Override
    public String toString() {
        return "Dosen{" +
                "nip='" + nip + '\'' +
                ", nama='" + nama + '\'' +
                ", bidangKeahlian='" + bidangKeahlian + '\'' +
                ", email='" + email + '\'' +
                ", noTelepon='" + noTelepon + '\'' +
                '}';
    }
    
    /**
     * Memeriksa kesamaan dua objek Dosen
     * @param obj Objek yang akan dibandingkan
     * @return true jika sama
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dosen dosen = (Dosen) obj;
        return nip.equals(dosen.nip);
    }
    
    /**
     * @return Hash code berdasarkan NIP
     */
    @Override
    public int hashCode() {
        return nip.hashCode();
    }
}