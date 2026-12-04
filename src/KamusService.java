import java.util.HashMap;

public class KamusService {
    private final HashMap<String, String> inggrisKeIndoMap;
    private final HashMap<String, String> indoKeInggrisMap;

    public KamusService() {
        inggrisKeIndoMap = new HashMap<>();
        indoKeInggrisMap = new HashMap<>();
        isiDataKosakata();
    }

    private void isiDataKosakata() {
        String[][] daftarKata = {
                // 110 Kosakata Bidang Informatika & Teknologi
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
                {"virtual", "maya"}, {"window", "jendela"},

                // 110 Kosakata Umum Dasar
                {"apple", "apel"}, {"bag", "tas"}, {"beautiful", "indah"},
                {"big", "besar"}, {"bird", "burung"}, {"black", "hitam"},
                {"blue", "biru"}, {"book", "buku"}, {"bread", "roti"},
                {"breakfast", "sarapan"}, {"brother", "saudara laki-laki"}, {"building", "gedung"},
                {"car", "mobil"}, {"cat", "kucing"}, {"chair", "kursi"},
                {"child", "anak"}, {"city", "kota"}, {"clean", "bersih"},
                {"clock", "jam dinding"}, {"clothes", "pakaian"}, {"coffee", "kopi"},
                {"cold", "dingin"}, {"color", "warna"}, {"country", "negara"},
                {"day", "hari"}, {"delicious", "lezat"}, {"doctor", "dokter"},
                {"dog", "anjing"}, {"door", "pintu"}, {"dream", "mimpi"},
                {"drink", "minum"}, {"earth", "bumi"}, {"easy", "mudah"},
                {"eat", "makan"}, {"evening", "sore"}, {"family", "keluarga"},
                {"fast", "cepat"}, {"father", "ayah"}, {"fire", "api"},
                {"fish", "ikan"}, {"flower", "bunga"}, {"food", "makanan"},
                {"friend", "teman"}, {"fruit", "buah"}, {"future", "masa depan"},
                {"garden", "taman"}, {"glass", "gelas"}, {"good", "baik"},
                {"green", "hijau"}, {"happy", "bahagia"}, {"hard", "keras"},
                {"health", "kesehatan"}, {"heart", "hati"}, {"help", "bantuan"},
                {"history", "sejarah"}, {"home", "rumah"}, {"hope", "harapan"},
                {"hospital", "rumah sakit"}, {"hot", "panas"}, {"hour", "jam"},
                {"house", "rumah tinggal"}, {"human", "manusia"}, {"hungry", "lapar"},
                {"idea", "ide"}, {"knowledge", "pengetahuan"}, {"learn", "belajar"},
                {"life", "kehidupan"}, {"light", "cahaya"}, {"listen", "mendengarkan"},
                {"love", "cinta"}, {"market", "pasar"}, {"milk", "susu"},
                {"money", "uang"}, {"moon", "bulan"}, {"morning", "pagi"},
                {"mother", "ibu"}, {"mountain", "gunung"}, {"music", "musik"},
                {"nature", "alam"}, {"new", "baru"}, {"night", "malam"},
                {"ocean", "samudra"}, {"office", "kantor"}, {"old", "tua"},
                {"open", "buka"}, {"paper", "kertas"}, {"peace", "kedamaian"},
                {"pen", "pulpen"}, {"people", "orang-orang"}, {"picture", "gambar"},
                {"place", "tempat"}, {"rain", "hujan"}, {"read", "membaca"},
                {"red", "merah"}, {"rice", "nasi"}, {"river", "sungai"},
                {"road", "jalan"}, {"room", "ruangan"}, {"sad", "sedih"},
                {"school", "sekolah"}, {"sea", "laut"}, {"sister", "saudara perempuan"},
                {"sky", "langit"}, {"sleep", "tidur"}, {"small", "kecil"},
                {"smile", "senyum"}, {"star", "bintang"}, {"student", "mahasiswa"},
                {"sun", "matahari"}, {"teacher", "guru"},

                // 85 Kata Kerja (Verbs) Sehari-hari
                {"accept", "menerima"}, {"achieve", "mencapai"}, {"agree", "setuju"},
                {"answer", "menjawab"}, {"arrive", "tiba"}, {"ask", "bertanya"},
                {"begin", "memulai"}, {"believe", "percaya"}, {"borrow", "meminjam"},
                {"bring", "membawa"}, {"build", "membangun"}, {"buy", "membeli"},
                {"call", "memanggil"}, {"carry", "mengangkut"}, {"change", "mengubah"},
                {"choose", "memilih"}, {"close", "menutup"}, {"come", "datang"},
                {"cook", "memasak"}, {"cry", "menangis"}, {"cut", "memotong"},
                {"dance", "menari"}, {"decide", "memutuskan"}, {"draw", "menggambar"},
                {"drive", "mengemudi"}, {"explain", "menjelaskan"}, {"fall", "jatuh"},
                {"feel", "merasakan"}, {"find", "menemukan"}, {"finish", "menyelesaikan"},
                {"fly", "terbang"}, {"follow", "mengikuti"}, {"forget", "melupakan"},
                {"forgive", "memaafkan"}, {"give", "memberi"}, {"go", "pergi"},
                {"grow", "tumbuh"}, {"hear", "mendengar"}, {"hold", "memegang"},
                {"jump", "melompat"}, {"keep", "menyimpan"}, {"know", "mengetahui"},
                {"laugh", "tertawa"}, {"leave", "meninggalkan"}, {"live", "tinggal"},
                {"look", "melihat"}, {"make", "membuat"}, {"meet", "bertemu"},
                {"move", "bergerak"}, {"need", "membutuhkan"}, {"pay", "membayar"},
                {"play", "bermain"}, {"prepare", "mempersiapkan"}, {"promise", "berjanji"},
                {"pull", "menarik"}, {"push", "mendorong"}, {"remember", "mengingat"},
                {"repair", "memperbaiki"}, {"return", "kembali"}, {"run", "berlari"},
                {"say", "berkata"}, {"see", "melihat"}, {"sell", "menjual"},
                {"send", "mengirim"}, {"share", "berbagi"}, {"sing", "bernyanyi"},
                {"sit", "duduk"}, {"speak", "berbicara"}, {"stand", "berdiri"},
                {"start", "mulai"}, {"stop", "berhenti"}, {"study", "belajar"},
                {"swim", "berenang"}, {"take", "mengambil"}, {"talk", "berbicara"},
                {"teach", "mengajar"}, {"think", "berpikir"}, {"travel", "bepergian"},
                {"understand", "memahami"}, {"walk", "berjalan"}, {"wash", "mencuci"},
                {"watch", "menonton"}, {"win", "menang"}, {"work", "bekerja"},
                {"write", "menulis"},

                // 65 Kata Sifat (Adjectives) Sehari-hari
                {"active", "aktif"}, {"angry", "marah"}, {"bad", "buruk"},
                {"brave", "berani"}, {"bright", "cerah"}, {"busy", "sibuk"},
                {"calm", "tenang"}, {"careful", "hati-hati"}, {"cheap", "murah"},
                {"clear", "jelas"}, {"clever", "pintar"}, {"comfortable", "nyaman"},
                {"correct", "benar"}, {"creative", "kreatif"}, {"dark", "gelap"},
                {"deep", "dalam"}, {"different", "berbeda"}, {"difficult", "sulit"},
                {"dirty", "kotor"}, {"dry", "kering"}, {"empty", "kosong"},
                {"expensive", "mahal"}, {"famous", "terkenal"}, {"far", "jauh"},
                {"free", "bebas"}, {"fresh", "segar"}, {"full", "penuh"},
                {"gentle", "lembut"}, {"great", "hebat"}, {"heavy", "berat"},
                {"high", "tinggi"}, {"honest", "jujur"}, {"important", "penting"},
                {"kind", "baik hati"}, {"lazy", "malas"}, {"long", "panjang"},
                {"loud", "keras"}, {"low", "rendah"}, {"modern", "modern"},
                {"near", "dekat"}, {"patient", "sabar"}, {"polite", "sopan"},
                {"poor", "miskin"}, {"quiet", "sunyi"}, {"rich", "kaya"},
                {"safe", "aman"}, {"sharp", "tajam"}, {"short", "pendek"},
                {"shy", "pemalu"}, {"sick", "sakit"}, {"silent", "diam"},
                {"simple", "sederhana"}, {"slow", "lambat"}, {"smart", "cerdas"},
                {"soft", "lunak"}, {"strong", "kuat"}, {"sweet", "manis"},
                {"tall", "tinggi"}, {"tired", "lelah"}, {"true", "benar"},
                {"warm", "hangat"}, {"weak", "lemah"}, {"wet", "basah"},
                {"white", "putih"}, {"yellow", "kuning"},

                // 40 Benda, Alam, Transportasi & Waktu
                {"airport", "bandara"}, {"animal", "hewan"}, {"beach", "pantai"},
                {"bicycle", "sepeda"}, {"bridge", "jembatan"}, {"bus", "bus"},
                {"camera", "kamera"}, {"forest", "hutan"}, {"gold", "emas"},
                {"hand", "tangan"}, {"head", "kepala"}, {"island", "pulau"},
                {"lake", "danau"}, {"leaf", "daun"}, {"letter", "surat"},
                {"magazine", "majalah"}, {"medicine", "obat"}, {"mirror", "cermin"},
                {"month", "bulan kalender"}, {"museum", "museum"}, {"newspaper", "koran"},
                {"phone", "telepon"}, {"plane", "pesawat"}, {"plate", "piring"},
                {"ship", "kapal"}, {"shoe", "sepatu"}, {"spoon", "sendok"},
                {"station", "stasiun"}, {"street", "jalan raya"}, {"time", "waktu"},
                {"train", "kereta api"}, {"tree", "pohon"}, {"umbrella", "payung"},
                {"village", "desa"}, {"water", "air"}, {"weather", "cuaca"},
                {"week", "minggu"}, {"wind", "angin"}, {"world", "dunia"},
                {"year", "tahun"}
        };

        for (String[] pasangan : daftarKata) {
            String inggris = pasangan[0].toLowerCase();
            String indo = pasangan[1].toLowerCase();

            // 1. Isi Map Inggris -> Indonesia
            inggrisKeIndoMap.put(inggris, pasangan[1]);

            // 2. Isi Map Indonesia -> Inggris (menggabungkan sinonim jika ada kata Indo yang sama)
            if (indoKeInggrisMap.containsKey(indo)) {
                indoKeInggrisMap.put(indo, indoKeInggrisMap.get(indo) + " / " + pasangan[0]);
            } else {
                indoKeInggrisMap.put(indo, pasangan[0]);
            }
        }
    }

    // Method 1: Inggris -> Indonesia
    public String cariTerjemahan(String kataInggris) throws KataTidakDitemukanException {
        if (kataInggris == null || kataInggris.trim().isEmpty()) {
            throw new KataTidakDitemukanException("Masukkan kata terlebih dahulu!");
        }

        String hasil = inggrisKeIndoMap.get(kataInggris.toLowerCase().trim());
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    // Method 2: Indonesia -> Inggris
    public String cariTerjemahanIndoKeInggris(String kataIndo) throws KataTidakDitemukanException {
        if (kataIndo == null || kataIndo.trim().isEmpty()) {
            throw new KataTidakDitemukanException("Masukkan kata terlebih dahulu!");
        }

        String hasil = indoKeInggrisMap.get(kataIndo.toLowerCase().trim());
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    public int getTotalKosakata() {
        return inggrisKeIndoMap.size();
    }

    public static void main(String[] args) {
        KamusService kamus = new KamusService();
        try {
            System.out.println("Inggris -> Indo ('algorithm'): " + kamus.cariTerjemahan("algorithm"));
            System.out.println("Indo -> Inggris ('algoritma'): " + kamus.cariTerjemahanIndoKeInggris("algoritma"));
            System.out.println("Indo -> Inggris ('layar'): " + kamus.cariTerjemahanIndoKeInggris("layar"));
        } catch (KataTidakDitemukanException e) {
            System.out.println("Peringatan: " + e.getMessage());
        }
    }
}