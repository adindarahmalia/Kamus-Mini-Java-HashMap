import java.util.HashMap;

public class KamusService {
    private final HashMap<String, String> kamusMap;

    public KamusService() {
        kamusMap = new HashMap<>();
        isiDataKosakata();
    }

    private void isiDataKosakata() {
        String[][] daftarKata = {
                {"algorithm", "algoritma"}, {"application", "aplikasi"}, {"array", "larik"},
                {"artificial", "buatan"}, {"backup", "cadangan"}, {"bandwidth", "lebar pita"},
                {"binary", "biner"}, {"browser", "peramban"}, {"bug", "kutu program"},
                {"byte", "bita"}, {"cache", "tembolok"}, {"cloud", "awan"},
                {"code", "kode"}, {"compiler", "kompilator"}, {"computer", "komputer"},
                {"connection", "koneksi"}, {"cursor", "kursor"}, {"cyber", "siber"},
                {"data", "data"}, {"database", "basis data"}, {"debug", "awakutu"},
                {"delete", "hapus"}, {"developer", "pengembang"}, {"device", "perangkat"},
                {"directory", "direktori"}, {"display", "tampilan"}, {"download", "unduh"},
                {"encryption", "enkripsi"}, {"error", "galat"}, {"exception", "pengecualian"},
                {"file", "berkas"}, {"firewall", "tembok api"}, {"folder", "map"},
                {"font", "huruf"}, {"framework", "kerangka kerja"}, {"function", "fungsi"},
                {"hardware", "perangkat keras"}, {"host", "inang"}, {"icon", "ikon"},
                {"index", "indeks"}, {"information", "informasi"}, {"input", "masukan"},
                {"install", "pasang"}, {"integer", "bilangan bulat"}, {"interface", "antarmuka"},
                {"internet", "internet"}, {"keyboard", "papan ketik"}, {"key", "kunci"},
                {"language", "bahasa"}, {"laptop", "komputer jinjing"}, {"layer", "lapisan"},
                {"library", "pustaka"}, {"link", "tautan"}, {"load", "muat"},
                {"login", "masuk"}, {"logout", "keluar"}, {"loop", "perulangan"},
                {"memory", "memori"}, {"menu", "menu"}, {"method", "metode"},
                {"monitor", "layar"}, {"mouse", "tetikus"}, {"network", "jaringan"},
                {"node", "simpul"}, {"null", "kosong"}, {"object", "objek"},
                {"offline", "luring"}, {"online", "daring"}, {"output", "keluaran"},
                {"password", "kata sandi"}, {"performance", "kinerja"}, {"pixel", "piksel"},
                {"pointer", "penunjuk"}, {"port", "gerbang"}, {"printer", "pencetak"},
                {"privacy", "privasi"}, {"process", "proses"}, {"program", "program"},
                {"protocol", "protokol"}, {"query", "kueri"}, {"queue", "antrean"},
                {"reboot", "mulai ulang"}, {"record", "rekaman"}, {"repository", "repositori"},
                {"request", "permintaan"}, {"response", "tanggapan"}, {"restore", "pulihkan"},
                {"router", "penghala"}, {"save", "simpan"}, {"screen", "layar"},
                {"search", "cari"}, {"security", "keamanan"}, {"server", "peladen"},
                {"software", "perangkat lunak"}, {"source", "sumber"}, {"stack", "tumpukan"},
                {"storage", "penyimpanan"}, {"string", "untai karakter"}, {"syntax", "sintaksis"},
                {"system", "sistem"}, {"table", "tabel"}, {"translate", "terjemahkan"},
                {"update", "pembaruan"}, {"upload", "unggah"}, {"user", "pengguna"},
                {"value", "nilai"}, {"variable", "variabel"}, {"version", "versi"},
                {"virtual", "maya"}, {"window", "jendela"}
        };

        for (String[] pasangan : daftarKata) {
            kamusMap.put(pasangan[0], pasangan[1]);
        }
    }

    public String cariTerjemahan(String kataInggris) throws KataTidakDitemukanException {
        if (kataInggris == null || kataInggris.trim().isEmpty()) {
            throw new KataTidakDitemukanException("Masukkan kata terlebih dahulu!");
        }

        String kunci = kataInggris.toLowerCase().trim();
        String hasil = kamusMap.get(kunci);

        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }

        return hasil;
    }

    public int getTotalKosakata() {
        return kamusMap.size();
    }

    public static void main(String[] args) {
        KamusService kamus = new KamusService();
        System.out.println("Total kosakata: " + kamus.getTotalKosakata());

        try {
            System.out.println("Arti 'algorithm': " + kamus.cariTerjemahan("algorithm"));
            System.out.println("Arti 'tes': " + kamus.cariTerjemahan("tes"));
        } catch (KataTidakDitemukanException e) {
            System.out.println("Peringatan: " + e.getMessage());
        }
    }
}