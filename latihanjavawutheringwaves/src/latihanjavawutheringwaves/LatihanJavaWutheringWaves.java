/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihanjavawutheringwaves;

import java.util.Scanner;

/**
 *
 * @author William
 */
public class LatihanJavaWutheringWaves {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        Resonator [] DaftarKarakter  = new Resonator[100];
        int ctrKarakter = 0;
        
        boolean permainan = true;
        while (permainan) {
            System.out.println("===== LOGIN =====");
            System.out.println("1. Main");
            System.out.println("0. Keluar");
            
            System.out.print("Pilihan: ");
            String inputan = scan.next();
            
            if (inputan.equals("1")) {
                boolean maingame = true;
                while (maingame) {
                    System.out.println("====== KARAKTER ======");
                    System.out.println("1. Tambah Karakter");
                    System.out.println("2. Ganti Data Karakter");
                    System.out.println("3. Lihat Karakter");
                    System.out.println("0. Keluar");
                    
                    System.out.print("Pilihan: ");
                    String pilihan = scan.next();
                    
                    scan.nextLine();
                    
                    if (pilihan.equals("1")) {
                        System.out.print("Nama Karakter: ");
                        String nama = scan.nextLine();
                        
                        System.out.print("Elemen Karakter: ");
                        String elemen = scan.nextLine();
                        
                        System.out.print("Level Karakter: ");
                        int level = scan.nextInt();
                        
                        boolean karaktersama = false;
                        for (int i = 0; i < ctrKarakter; i++) {
                            if (DaftarKarakter[i].getNama().equals(nama)){
                                karaktersama = true;
                            }
                        }
                        if (!karaktersama) {
                            DaftarKarakter[ctrKarakter] = new Resonator(nama, elemen, level);
                            ctrKarakter++;
                            System.out.println("Karakter Berhasil Ditambahkan.");
                        } else {
                            System.out.println("Nama Karakter Tidak Boleh Sama!");
                        }
                    } else if (pilihan.equals("2")) {
                        boolean gantiisi = true;
                        if (ctrKarakter <= 0) {
                            gantiisi = false;
                            System.out.println("Belum Ada Karakter Yang Ditambahkan");
                        }
                        while (gantiisi) {
                            System.out.println("===== GANTI DATA KARAKTER =====");
                            System.out.println("1. Ganti Nama Karakter");
                            System.out.println("2. Ganti Elemen Karakter");
                            System.out.println("3. Ganti Level Karakter");
                            System.out.println("0. Keluar");
                            
                            System.out.print("Pilihan: ");
                            String ganti = scan.next();
                            
                            scan.nextLine();
                            
                            if (ganti.equals("1")) {
                                for (int i = 0; i < ctrKarakter; i++) {
                                    System.out.println(i+1+". "+ DaftarKarakter[i].getNama() + " - Elemen: " + DaftarKarakter[i].getElemen() + " - Level: " + DaftarKarakter[i].getLevel());
                                }
                                
                                System.out.print("Ganti Nomor Berapa :");
                                int nomor = scan.nextInt();
                                nomor -= 1 ;
                                
                                scan.nextLine();
                                if (ctrKarakter > nomor) {
                                    System.out.print("Nama Baru: ");
                                    String namaBaru = scan.nextLine();
                                    boolean namasama = false;
                                    for (int i = 0; i < ctrKarakter; i++) {
                                        if (DaftarKarakter[i].getNama().equals(namaBaru)){
                                            namasama = true;
                                            System.out.println("Nama Karakter Sudah Ada.");
                                        }
                                    }
                                    if (!namasama) {
                                        System.out.println("Berhasil Mengganti Nama Karakter: " + DaftarKarakter[nomor].getNama() + " Menjadi " + namaBaru);
                                        DaftarKarakter[nomor].setNama(namaBaru);
                                    }
                                } else {
                                    System.out.println("Tidak Ada Karakter Untuk Diubah");
                                }
                                
                            } else if (ganti.equals("2")) {
                                for (int i = 0; i < ctrKarakter; i++) {
                                    System.out.println(i+1+". "+ DaftarKarakter[i].getNama() + " - Elemen: " + DaftarKarakter[i].getElemen() + " - Level: " + DaftarKarakter[i].getLevel());
                                }
                                
                                System.out.print("Ganti Nomor Berapa :");
                                int nomor = scan.nextInt();
                                nomor -= 1 ;
                                
                                scan.nextLine();
                                if (ctrKarakter > nomor) {
                                    System.out.print("Elemen Baru: ");
                                    String elemenBaru = scan.nextLine();
                                    System.out.println("Berhasil Mengganti Elemen Karakter: " + DaftarKarakter[nomor].getElemen() + " Menjadi " + elemenBaru);
                                    DaftarKarakter[nomor].setElemen(elemenBaru);
                                } else {
                                    System.out.println("Tidak Ada Karakter Untuk Diubah");
                                }
                                
                            } else if (ganti.equals("3")) {
                                for (int i = 0; i < ctrKarakter; i++) {
                                    System.out.println(i+1+". "+ DaftarKarakter[i].getNama() + " - Elemen: " + DaftarKarakter[i].getElemen() + " - Level: " + DaftarKarakter[i].getLevel());
                                }
                                
                                System.out.print("Ganti Nomor Berapa :");
                                int nomor = scan.nextInt();
                                nomor -= 1 ;
                                
                                scan.nextLine();
                                
                                if (ctrKarakter > nomor) {
                                    System.out.print("Level Baru: ");
                                    String levelBaru = scan.nextLine();
                                    System.out.println("Berhasil Mengganti Level Karakter: " + DaftarKarakter[nomor].getLevel() + " Menjadi " + levelBaru);
                                    DaftarKarakter[nomor].setElemen(levelBaru);
                                } else {
                                    System.out.println("Tidak Ada Karakter Untuk Diubah");
                                }
                            } else if (ganti.equals("0")) {
                                gantiisi = false;
                            } else {
                                System.out.println("Inputan Tidak Sesuai!");
                            }
                        }
                    } else if (pilihan.equals("3")) {
                        boolean liatlist = true;
                        if (ctrKarakter == 0) {
                            liatlist = false;
                            System.out.println("Belum Ada Karakter Dalam List");
                        }
                        while (liatlist) {
                            System.out.println("==== Liat Data Karakter ====");
                            System.out.println("1. Urut Mulai Dari Level Terendah");
                            System.out.println("2. Urut Mulai Dari Level Tertinggi");
                            System.out.println("0. Kembali");
                            
                            System.out.print("Pilihan: ");
                            String urutkan = scan.next();
                            
                            if (urutkan.equals("1")) {
                                for (int i = 0; i < ctrKarakter-1; i++) {
                                    int terendah = i;
                                    for (int j = i+1; j < ctrKarakter; j++) {
                                        if (DaftarKarakter[j].getLevel() < DaftarKarakter[terendah].getLevel()) {
                                            terendah = j;
                                        }
                                    }
                                    
                                    Resonator temp = DaftarKarakter[i];
                                    DaftarKarakter[i] = DaftarKarakter[terendah];
                                    DaftarKarakter[terendah] = temp;
                                }
                                
                                System.out.println("====== DAFTAR KARAKTER ======");
                                for (int i = 0; i < ctrKarakter; i++) {
                                    System.out.println( i+1 + ". " + DaftarKarakter[i].getNama() + " - Elemen: " + DaftarKarakter[i].getElemen() + " - Level: " + DaftarKarakter[i].getLevel());
                                }
                                
                            } else if (urutkan.equals("2")) {
                                for (int i = 0; i < ctrKarakter-1; i++) {
                                    int tertinggi = i;
                                    for (int j = i+1; j < ctrKarakter; j++) {
                                        if (DaftarKarakter[j].getLevel() > DaftarKarakter[tertinggi].getLevel()) {
                                            tertinggi = j;
                                        }
                                    }
                                    Resonator temp = DaftarKarakter[i];
                                    DaftarKarakter[i] = DaftarKarakter[tertinggi];
                                    DaftarKarakter[tertinggi] = temp;
                                }
                                System.out.println("====== DAFTAR KARAKTER ======");
                                for (int i = 0; i < ctrKarakter; i++) {
                                    System.out.println( i+1 + ". " + DaftarKarakter[i].getNama() + " - Elemen: " + DaftarKarakter[i].getElemen() + " - Level: " + DaftarKarakter[i].getLevel());
                                }
                            } else if (urutkan.equals("0")) {
                                liatlist = false;
                            } else {
                                System.out.println("Inputan Tidak Sesuai! ");
                            }
                        }
                        
                    } else if (pilihan.equals("0")) {
                        maingame = false;
                    } else {
                        System.out.println("Inputan Tidak Sesuai!");
                    }
                }
            } else if (inputan.equals("0")) {
                System.out.println("Terimakasih Sudah Bermain");
                permainan = false;
            } else {
                System.out.println("Inputan Tidak Sesuai! ");
            }
            
        }
    }
    
}
