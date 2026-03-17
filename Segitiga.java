package com.mycompany.tugas6_objekdankelas_pbo;

public class Segitiga {
    double alas;
    double tinggi;
    double sisi;
    
    public Segitiga() {
        alas = 1;
        tinggi = 1;
        sisi = 1;
    }
    
    public Segitiga(double alasBaru, double tinggiBaru, double sisiBaru) {
        alas = alasBaru;
        tinggi = tinggiBaru;
        sisi = sisiBaru;
    }
    
    public double getLuas() {
        return 0.5 * alas * tinggi;
    }
    
    public double getKeliling() {
        return alas + tinggi + sisi;
    }
    
    public void getAlas(double alasBaru) {
        alas = alasBaru;
    }
    
    public void getTinggi(double tinggiBaru) {
        tinggi  = tinggiBaru;
    }
    
    public void getSisi(double sisiBaru) {
        sisi = sisiBaru;
    }
}
