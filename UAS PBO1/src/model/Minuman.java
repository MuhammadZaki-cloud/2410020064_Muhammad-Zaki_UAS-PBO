package model;

public class Minuman {
    private int idMinuman;
    private String namaMinuman;
    private String kategori;
    private double harga;
    private int stok;

    public Minuman() {
    }

    public Minuman(int idMinuman, String namaMinuman, String kategori, double harga, int stok) {
        this.idMinuman = idMinuman;
        this.namaMinuman = namaMinuman;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public int getIdMinuman() {
        return idMinuman;
    }

    public void setIdMinuman(int idMinuman) {
        this.idMinuman = idMinuman;
    }

    public String getNamaMinuman() {
        return namaMinuman;
    }

    public void setNamaMinuman(String namaMinuman) {
        this.namaMinuman = namaMinuman;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}
