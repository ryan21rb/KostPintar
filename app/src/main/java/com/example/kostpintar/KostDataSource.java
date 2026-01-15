package com.example.kostpintar;

import java.util.List;

public interface KostDataSource {
    void tambahData(Penghuni p);
    List<Penghuni> ambilSemuaData();
    void updateData(Penghuni p);
    void hapusData(int id);
}