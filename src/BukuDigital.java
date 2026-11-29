public class BukuDigital extends Buku implements DapatDiunduh {
    private final double ukuranMB;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        super(judul, penulis, harga);
        this.ukuranMB = ukuranMB;
    }

    @Override
    public int getHargaAkhir() {
        return getHarga() * 80 / 100;
    }

    @Override
    public String getKeterangan() {
        return ukuranMB + " MB, diskon 20%";
    }

    @Override
    public String linkUnduh() {
        return "https://toko.buku/ebook/" + slug();
    }

    @Override
    void daftarkanKe(Keranjang keranjang) {
        keranjang.catatDapatDiunduh(this);
    }
}