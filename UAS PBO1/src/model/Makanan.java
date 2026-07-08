package model;

public class Makanan {
    private int idMakanan;
    private String namaMakanan;
    private String kategori;
    private double harga;
    private int stok;

    public Makanan() {
    }

    public Makanan(int idMakanan, String namaMakanan, String kategori, double harga, int stok) {
        this.idMakanan = idMakanan;
        this.namaMakanan = namaMakanan;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public int getIdMakanan() {
        return idMakanan;
    }

    public void setIdMakanan(int idMakanan) {
        this.idMakanan = idMakanan;
    }

    public String getNamaMakanan() {
        return namaMakanan;
    }

    public void setNamaMakanan(String namaMakanan) {
        this.namaMakanan = namaMakanan;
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
