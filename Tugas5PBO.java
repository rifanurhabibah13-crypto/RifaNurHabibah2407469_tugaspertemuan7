/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas5pbo;

/**
 *
 * @author LENOVO
 */

import java.util.Scanner;

class Stopwatch {
    // Memenuhi poin enkapsulasi: atribut diset private
    private long startTime;
    private long endTime;

    // No-arg constructor
    public Stopwatch() {
        this.startTime = System.currentTimeMillis();
    }

    // Getter untuk startTime
    public long getStartTime() {
        return this.startTime;
    }

    // Getter untuk endTime
    public long getEndTime() {
        return this.endTime;
    }

    // Method untuk memulai/reset stopwatch
    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    // Method untuk menghentikan stopwatch
    public void stop() {
        this.endTime = System.currentTimeMillis();
    }

    // Method untuk menghitung total waktu dalam milidetik
    public long getElapsedTime() {
        return this.endTime - this.startTime;
    }
}

public class Tugas5PBO {
    public static void main(String[] args) {
        // Inisialisasi objek sesuai instruksi soal
        Stopwatch sw = new Stopwatch();

        // Menjalankan method start
        sw.start();
        System.out.println("Stopwatch sedang berjalan...");

        // Simulasi beban kerja (Sorting atau Loop)
        // Bagian ini untuk memberi jeda waktu agar tidak 0 ms
        for (int i = 0; i < 100000000; i++) {
            // Proses simulasi
        }
        // Menjalankan method stop
        sw.stop();

        // Output yang diinginkan
        System.out.println("\n==== Hasil Pengukuran Waktu ====");
        System.out.println("Waktu Mulai   : " + sw.getStartTime() + " ms");
        System.out.println("Waktu Selesai : " + sw.getEndTime() + " ms");
        System.out.println("Waktu Berjalan: " + sw.getElapsedTime() + " milidetik");
    }
}