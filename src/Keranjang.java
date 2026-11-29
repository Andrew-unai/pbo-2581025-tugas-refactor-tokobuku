import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private final List<Buku> isi = new ArrayList<>();
    private final List<DapatDikirim> dapatDikirim = new ArrayList<>();
    private final List<DapatDiunduh> dapatDiunduh = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
        buku.daftarkanKe(this);
    }

    void catatDapatDikirim(DapatDikirim item) {
        dapatDikirim.add(item);
    }

    void catatDapatDiunduh(DapatDiunduh item) {
        dapatDiunduh.add(item);
    }

    public List<Buku> getIsi() {
        return isi;
    }

    public List<DapatDiunduh> getDapatDiunduh() {
        return dapatDiunduh;
    }

    public int jumlahItem() {
        return isi.size();
    }

    public int totalBelanja() {
        int total = 0;
        for (Buku b : isi) {
            total += b.getHargaAkhir();
        }
        return total;
    }

    public int totalBeratGram() {
        int total = 0;
        for (DapatDikirim d : dapatDikirim) {
            total += d.getBeratGram();
        }
        return total;
    }
}