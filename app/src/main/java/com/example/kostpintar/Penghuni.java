package com.example.kostpintar; // Sesuaikan dengan package kamu

public class Penghuni {
    private int id;
    private String nama;
    private String kamar;
    private String status; // Lunas atau Nunggak

    public Penghuni(int id, String nama, String kamar, String status) {
        this.id = id;
        this.nama = nama;
        this.kamar = kamar;
        this.status = status;
    }

    // Getter (Encapsulation)
    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getKamar() { return kamar; }
    public String getStatus() { return status; }
}