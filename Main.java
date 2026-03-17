package com.mycompany.tugas6_objekdankelas_pbo;

public class Main {
    public static void main (String[] args) {
        Segitiga segitiga1 = new Segitiga();
        System.out.println ("Segitiga 1");
        System.out.println ("Luas : " + segitiga1.getLuas());
        System.out.println ("Keliling : " + segitiga1.getKeliling());
        
        Segitiga segitiga2 = new Segitiga(30, 10, 90);
        System.out.println ("Segitiga 2");
        System.out.println ("Luas : " + segitiga2.getLuas());
        System.out.println ("Keliling : " + segitiga2.getKeliling());
        
        Segitiga segitiga3 = new Segitiga(20, 30, 60);
        System.out.println ("Segitiga 3");
        System.out.println ("Luas : " + segitiga3.getLuas());
        System.out.println ("Keliling : " + segitiga3.getKeliling());
    }
}
