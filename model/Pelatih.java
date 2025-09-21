/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ekskulbasket1.model;

/**
 *
 * @author Lenovo GK
 */
public class Pelatih extends Anggota {
    private String spesialisasi;

    public Pelatih(int id, String nama, String spesialisasi) {
        super(id, nama, spesialisasi);  // cuma id & nama
        this.spesialisasi = spesialisasi;
    }

    public String getSpesialisasi() { return spesialisasi; }
    public void setSpesialisasi(String spesialisasi) { this.spesialisasi = spesialisasi; }

    @Override
    public String tampilInfo() {
        return "ID: " + getId() +
               ", Nama: " + getNama() +
               ", Spesialisasi: " + spesialisasi;
    }
}