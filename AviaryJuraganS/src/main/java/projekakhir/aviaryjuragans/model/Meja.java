package projekakhir.aviaryjuragans.model;

public record Meja(int id, String nomor, int kapasitas, String jenis) {

    /** Teks yang tampil di combo "Pilih Meja". */
    @Override
    public String toString() {
        return nomor + " - " + jenis + " (" + kapasitas + " kursi)";
    }
}
