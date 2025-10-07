import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FRSResponder {
    private Map<String, String> responses;
    private Random random;
    
    public FRSResponder() {
        responses = new HashMap<>();
        random = new Random();
        setupResponses();
    }
    
    private void setupResponses() {
        responses.put("help", "Saya bisa bantu dengan: daftar mata kuliah, lihat FRS, tambah matkul, info SKS");
        responses.put("bantuan", "Ketik: help untuk bantuan, login untuk masuk, matkul untuk lihat mata kuliah");
        responses.put("matkul", "Untuk lihat mata kuliah, pilih menu 'Lihat Mata Kuliah' di menu utama");
        responses.put("daftar", "Daftar mata kuliah melalui menu 'Kelola FRS' setelah login");
        responses.put("tambah", "Tambah mata kuliah di menu Kelola FRS -> Tambah Mata Kuliah");
        responses.put("frs", "FRS adalah Formulir Rencana Studi untuk memilih mata kuliah semester ini");
        responses.put("lihat frs", "Lihat FRS di menu Kelola FRS -> Lihat FRS");
        responses.put("sks", "SKS adalah Satuan Kredit Semester. Setiap matkul punya 2-4 SKS");
        responses.put("berapa sks", "Total SKS akan tampil otomatis di FRS setelah pilih mata kuliah");
        responses.put("login", "Login dengan NRP di menu 'Login Mahasiswa'. Contoh NRP: 5025241019");
        responses.put("nrp", "NRP adalah Nomor Registrasi Pokok. Contoh: 5025241019");
        responses.put("error", "Jika ada error, coba login ulang atau hubungi admin");
        responses.put("gagal", "Pastikan sudah login dan memilih matkul sesuai semester");
    }
    
    public String getResponse(String input) {
        String lowerInput = input.toLowerCase();
        
        for (String keyword : responses.keySet()) {
            if (lowerInput.contains(keyword)) {
                return responses.get(keyword);
            }
        }
        
        return getDefaultResponse();
    }
    
    private String getDefaultResponse() {
        String[] defaults = {
            "Maaf, saya tidak mengerti. Coba tanya tentang: mata kuliah, FRS, atau SKS",
            "Tanyakan tentang: cara daftar mata kuliah, lihat FRS, atau info login",
            "Ketik 'help' untuk melihat apa yang bisa saya bantu",
            "Saya bisa bantu dengan FRS. Coba tanya lebih spesifik"
        };
        return defaults[random.nextInt(defaults.length)];
    }
    
    public void showHelp() {
        System.out.println("\n=== BANTUAN FRS ===");
        System.out.println("Kata kunci yang bisa ditanyakan:");
        System.out.println("- help, bantuan");
        System.out.println("- matkul, daftar, tambah");
        System.out.println("- frs, lihat frs");
        System.out.println("- sks, berapa sks");
        System.out.println("- login, nrp");
        System.out.println("- error, gagal");
    }
}