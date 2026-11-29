public class Toko {
    private final Keranjang keranjang;
    private final StrukPrinter printer;
    private final PenyimpanRiwayat riwayat;
    private final PengirimNotifikasi notifikasi;

    public Toko(Keranjang keranjang, StrukPrinter printer,
                PenyimpanRiwayat riwayat, PengirimNotifikasi notifikasi) {
        this.keranjang = keranjang;
        this.printer = printer;
        this.riwayat = riwayat;
        this.notifikasi = notifikasi;
    }

    public void tambah(Buku buku) {
        keranjang.tambah(buku);
    }

    public void checkout(String pelanggan, String alamatEmail, MetodeBayar metode) {
        int totalBelanja = keranjang.totalBelanja();
        int bayar = metode.hitungTotalBayar(totalBelanja);

        printer.cetak(pelanggan, keranjang, metode, totalBelanja, bayar);

        riwayat.simpan(pelanggan + ";" + keranjang.jumlahItem() + " buku;" + Rupiah.format(bayar));
        notifikasi.kirim(alamatEmail,
                "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}