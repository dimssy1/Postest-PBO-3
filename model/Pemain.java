/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ekskulbasket1.model;

/**
 *
 * @author Lenovo GK
 */
public class Pemain extends Anggota {
    private String posisi;

    public Pemain(int id, String nama, String kelas, String posisi) {
        super(id, nama, kelas);
        this.posisi = posisi;
    }

    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }

    @Override
    public String tampilInfo() {
        return super.tampilInfo() + ", Posisi: " + posisi;
    }
}
