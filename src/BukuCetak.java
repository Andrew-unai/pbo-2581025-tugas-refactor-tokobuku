public class BukuCetak extends Buku implements DapatDikirim {
    private static final int BATAS_GRAM_PER_TARIF = 500;
    private static final int TARIF_ONGKIR = 5000;

    private final int beratGram;

    public BukuCetak(String judul, String penulis, int harga, int beratGram) {
        super(judul, penulis, harga);
        this.beratGram = beratGram;
    }

    @Override
    public int getBeratGram() {
        return beratGram;
    }

    public int getOngkir() {
        int kelipatan = (beratGram + BATAS_GRAM_PER_TARIF - 1) / BATAS_GRAM_PER_TARIF;
        return kelipatan * TARIF_ONGKIR;
    }

    @Override
    public int getHargaAkhir() {
        return getHarga() + getOngkir();
    }

    @Override
    public String getKeterangan() {
        return beratGram + " gram, ongkir " + Rupiah.format(getOngkir());
    }

    @Override
    void daftarkanKe(Keranjang keranjang) {
        keranjang.catatDapatDikirim(this);
    }
}