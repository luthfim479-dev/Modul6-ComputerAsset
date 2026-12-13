package com.usm.asset.external;

public class LegacyWarehouseSystem {
    public int simpanBarangGudang(String kodeUnik, String deskripsiBarang, String kodeRak) {
        System.out.println("[LEGACY ERP] Menyimpan -> Kode: " + kodeUnik
                + " | Info: " + deskripsiBarang + " | Lokasi: " + kodeRak);
        return 200; // Kode 200 menandakan sukses di sistem lama
    }
}