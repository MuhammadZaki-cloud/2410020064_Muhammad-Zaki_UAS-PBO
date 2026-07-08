package model;

public class Snack {
    private int idSnack;
    private String namaSnack;
    private String kategori;
    private double harga;
    private int stok;

    public Snack() {
    }

    public Snack(int idSnack, String namaSnack, String kategori, double harga, int stok) {
        this.idSnack = idSnack;
        this.namaSnack = namaSnack;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public int getIdSnack() {
        return idSnack;
    }

    public void setIdSnack(int idSnack) {
        this.idSnack = idSnack;
    }

    public String getNamaSnack() {
        return namaSnack;
    }

    public void setNamaSnack(String namaSnack) {
        this.namaSnack = namaSnack;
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
