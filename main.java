package mafasia;

import java.util.Scanner;

class Main {
    public static void tampilkanMenu() {
        System.out.println("\n===== MaFaSiA Main ====");
        System.out.println("1. Buying Transaction");
        System.out.println("2. Transaction History");
        System.out.println("3. OUT");
        System.out.print("Select Menu : ");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Minta username untuk mencatat transaksi.
        System.out.print("Username : ");
        String username = in.nextLine();

        Pembayaran pembayaran = new Pembayaran();
        String[] riwayat = new String[100];
        int[] totalRiwayat = new int[100];
        int jumlahTransaksi = 0;
        int menu;

        do {
            tampilkanMenu();
            menu = in.nextInt();

            switch (menu) {
                case 1: {
                    Paket paketDipilih = null;

                    do {
                        Paket.printKatalogPaket(Paket.daftarPaket());
                        System.out.print("Select Packet : ");
                        int pilihan = in.nextInt();
                        paketDipilih = Paket.pilihPaket(Paket.daftarPaket(), pilihan);

                        if (paketDipilih == null) {
                            System.out.println("Pilihan Paket Tidak Valid, try again!");
                        }
                    } while (paketDipilih == null);

                    System.out.println("You chose " + paketDipilih.getNama());

                    System.out.print("Durasi (bulan) : ");
                    int durasi = in.nextInt();

                    in.nextLine();
                    System.out.print("Promo Code : ");
                    String promo = in.nextLine();

                    System.out.println("\n==== PAYMENT METHOD ====");
                    System.out.println("1. Transfer");
                    System.out.println("2. E-Wallet");
                    System.out.println("3. Credit Card");
                    System.out.print("Select Method : ");
                    int metode = in.nextInt();
                    pembayaran.setUsername(username);
                    int total = pembayaran.hitungTotal(
                        paketDipilih, durasi, promo, metode
                    );

                    if (total > 0) {
                        riwayat[jumlahTransaksi] = paketDipilih.getNama();
                        totalRiwayat[jumlahTransaksi] = total;
                        jumlahTransaksi++;
                        System.out.println("\nTransaksi berhasil !");
                    } else {
                        System.out.println("\nTransaksi gagal !");
                    }
                    break;
                }

                case 2: {
                    System.out.println("\n==== TRANSACTION HISTORY ====");
                    int totalSemua = 0;

                    if (jumlahTransaksi == 0) {
                        System.out.println("Belum ada Transaksi.");
                    } else {
                        for (int i = 0; i < jumlahTransaksi; i++) {
                            System.out.println("\nTransaksi ke-" + (i + 1));
                            System.out.println("Paket : " + riwayat[i]);
                            System.out.println("Total : Rp" + totalRiwayat[i]);
                            totalSemua += totalRiwayat[i];
                        }
                        System.out.println("---------------------");
                        System.out.println("Total seluruh pembelian : Rp" + totalSemua);
                    }
                    break;
                }

                case 3: {
                    System.out.println("\nTerima kasih telah menggunakan MAFASIA! Terus Berlangganan dengan Kami Yaa!");
                    break;
                }

                default: {
                    System.out.println("Pilihan menu tidak valid!");
                    break;
                }
            }
        } while (menu != 3);

        in.close();
    }
}