import java.util.Scanner;
import java.util.Locale;
import java.text.NumberFormat;

public class KalkulatorTagihanPDAM {

    static Scanner input = new Scanner(System.in);

    static NumberFormat rupiah =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    static final String RESET = "\u001B[0m";
    static final String CYAN = "\u001B[36m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";

    static final double BATAS_MAKSIMUM = 1000000000;

    // TARIF SIMULASI (per m3) - golongan 1: Rumah Tangga, golongan 2: Niaga
    static final double[][] TARIF = {
        {3000, 4500, 6500},     // Rumah Tangga: blok 1, 2, 3
        {7000, 9000, 12000}     // Niaga: blok 1, 2, 3
    };
    static final String[] NAMA_GOLONGAN = {"Rumah Tangga", "Niaga"};
    static final double BATAS_BLOK1 = 10;   // 0 - 10 m3
    static final double BATAS_BLOK2 = 20;   // 11 - 20 m3, di atasnya blok 3
    static final double[] BIAYA_BEBAN = {15000, 40000};
    static final double BIAYA_ADMIN = 2500;
    static final double DENDA_PER_BULAN = 5000;

    public static void main(String[] args) {

        input.useLocale(Locale.US);
        int pilihan = 0;

        do {
            tampilkanHeader();
            tampilkanMenu();

            System.out.print(CYAN + "Pilih menu [1-6] : " + RESET);

            if (input.hasNextInt()) {
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        hitungPemakaian();
                        break;
                    case 2:
                        hitungBiayaAir();
                        break;
                    case 3:
                        hitungTagihan();
                        break;
                    case 4:
                        prosesPembayaran();
                        break;
                    case 5:
                        informasi();
                        break;
                    case 6:
                        System.out.println(GREEN);
                        System.out.println("======================================");
                        System.out.println(" TERIMA KASIH TELAH MENGGUNAKAN");
                        System.out.println("    KALKULATOR TAGIHAN PDAM");
                        System.out.println("======================================");
                        System.out.println(RESET);
                        break;
                    default:
                        System.out.println(RED +
                            "ERROR: Pilihan menu tidak tersedia!" + RESET);
                }
            } else {
                System.out.println(RED +
                    "ERROR: Pilihan harus berupa angka!" + RESET);
                input.next();
                pilihan = 0;
            }

            if (pilihan != 6) {
                jeda();
            }

        } while (pilihan != 6);

        input.close();
    }

    static void tampilkanHeader() {
        System.out.println(CYAN);
        System.out.println("==========================================");
        System.out.println("        KALKULATOR TAGIHAN PDAM");
        System.out.println("      PERUSAHAAN DAERAH AIR MINUM");
        System.out.println("==========================================");
        System.out.println(RESET);
    }

    static void tampilkanMenu() {
        System.out.println(BLUE);
        System.out.println("+----------------------------------------+");
        System.out.println("|               MENU UTAMA               |");
        System.out.println("+----------------------------------------+");
        System.out.println("|  1. Menghitung Pemakaian Air           |");
        System.out.println("|  2. Menghitung Biaya Air               |");
        System.out.println("|  3. Menghitung Total Tagihan           |");
        System.out.println("|  4. Pembayaran dan Kembalian           |");
        System.out.println("|  5. Informasi Program                  |");
        System.out.println("|  6. Keluar                             |");
        System.out.println("+----------------------------------------+");
        System.out.println(RESET);
    }

    // VALIDASI INPUT ANGKA
    static double inputAngka(String pesan) {
        double nilai;

        while (true) {
            System.out.print(YELLOW + pesan + RESET);

            if (input.hasNextDouble()) {
                nilai = input.nextDouble();

                if (!Double.isFinite(nilai)) {
                    System.out.println(RED +
                        "ERROR: Angka tidak valid!" + RESET);
                } else if (nilai < 0) {
                    System.out.println(RED +
                        "ERROR: Nilai tidak boleh negatif!" + RESET);
                } else if (nilai > BATAS_MAKSIMUM) {
                    System.out.println(RED +
                        "ERROR: Nilai melebihi batas maksimum!" + RESET);
                } else {
                    return nilai;
                }
            } else {
                System.out.println(RED +
                    "ERROR: Input harus berupa angka!" + RESET);
                input.next();
            }
        }
    }

    // VALIDASI METER AKHIR (TIDAK BOLEH LEBIH KECIL DARI METER AWAL)
    static double inputMeterAkhir(String pesan, double meterAwal) {
        double nilai;

        while (true) {
            nilai = inputAngka(pesan);

            if (nilai < meterAwal) {
                System.out.println(RED +
                    "ERROR: Meter akhir tidak boleh lebih kecil dari meter awal!"
                    + RESET);
            } else {
                return nilai;
            }
        }
    }

    // VALIDASI GOLONGAN PELANGGAN
    static int inputGolongan() {
        int pilihan;

        while (true) {
            System.out.print(YELLOW +
                "Golongan (1=Rumah Tangga, 2=Niaga) : " + RESET);

            if (input.hasNextInt()) {
                pilihan = input.nextInt();

                if (pilihan < 1 || pilihan > 2) {
                    System.out.println(RED +
                        "ERROR: Golongan harus 1 atau 2!" + RESET);
                } else {
                    return pilihan - 1;
                }
            } else {
                System.out.println(RED +
                    "ERROR: Golongan harus berupa bilangan bulat!" + RESET);
                input.next();
            }
        }
    }

    // VALIDASI JUMLAH BULAN TUNGGAKAN
    static int inputBulanTunggakan() {
        int bulan;

        while (true) {
            System.out.print(YELLOW +
                "Bulan keterlambatan (0-12)          : " + RESET);

            if (input.hasNextInt()) {
                bulan = input.nextInt();

                if (bulan < 0 || bulan > 12) {
                    System.out.println(RED +
                        "ERROR: Bulan harus antara 0 sampai 12!" + RESET);
                } else {
                    return bulan;
                }
            } else {
                System.out.println(RED +
                    "ERROR: Bulan harus berupa bilangan bulat!" + RESET);
                input.next();
            }
        }
    }

    // HITUNG BIAYA AIR PROGRESIF (3 BLOK)
    static double biayaAir(double pemakaian, int golongan) {
        double t1 = TARIF[golongan][0];
        double t2 = TARIF[golongan][1];
        double t3 = TARIF[golongan][2];

        if (pemakaian <= BATAS_BLOK1) {
            return pemakaian * t1;
        } else if (pemakaian <= BATAS_BLOK2) {
            return (BATAS_BLOK1 * t1)
                 + ((pemakaian - BATAS_BLOK1) * t2);
        } else {
            return (BATAS_BLOK1 * t1)
                 + ((BATAS_BLOK2 - BATAS_BLOK1) * t2)
                 + ((pemakaian - BATAS_BLOK2) * t3);
        }
    }

    // MENGHITUNG PEMAKAIAN
    static void hitungPemakaian() {
        System.out.println(CYAN + "\n===== PERHITUNGAN PEMAKAIAN AIR =====" + RESET);

        double awal = inputAngka("Masukkan meter awal (m3)  : ");
        double akhir = inputMeterAkhir("Masukkan meter akhir (m3) : ", awal);

        double pemakaian = akhir - awal;

        System.out.println(GREEN);
        System.out.println("========== HASIL PERHITUNGAN ==========");
        System.out.println("Rumus       : Pemakaian = Meter Akhir - Meter Awal");
        System.out.printf("Perhitungan : %.2f - %.2f%n", akhir, awal);
        System.out.printf("Pemakaian   : %.2f m3%n", pemakaian);
        System.out.printf("Pemakaian   : %.0f liter%n", pemakaian * 1000);
        System.out.println("=======================================");
        System.out.println(RESET);
    }

    // MENGHITUNG BIAYA AIR
    static void hitungBiayaAir() {
        System.out.println(CYAN + "\n===== PERHITUNGAN BIAYA AIR =====" + RESET);

        int golongan = inputGolongan();
        double pemakaian = inputAngka("Pemakaian air (m3)                  : ");

        double biaya = biayaAir(pemakaian, golongan);

        System.out.println(GREEN);
        System.out.println("========== HASIL PERHITUNGAN ==========");
        System.out.println("Golongan   : " + NAMA_GOLONGAN[golongan]);
        System.out.printf("Pemakaian  : %.2f m3%n", pemakaian);
        System.out.println("Biaya air  : " + rupiah.format(biaya));

        if (pemakaian <= BATAS_BLOK1) {
            System.out.println("Kategori   : Hemat (blok 1)");
        } else if (pemakaian <= BATAS_BLOK2) {
            System.out.println("Kategori   : Sedang (blok 2)");
        } else {
            System.out.println("Kategori   : Boros (blok 3)");
        }

        System.out.println("=======================================");
        System.out.println(RESET);
    }

    // MENGHITUNG TOTAL TAGIHAN
    static void hitungTagihan() {
        System.out.println(CYAN + "\n===== PERHITUNGAN TOTAL TAGIHAN =====" + RESET);

        int golongan = inputGolongan();
        double awal = inputAngka("Masukkan meter awal (m3)          : ");
        double akhir = inputMeterAkhir("Masukkan meter akhir (m3)         : ", awal);
        int bulan = inputBulanTunggakan();

        double pemakaian = akhir - awal;
        double biayaAir = biayaAir(pemakaian, golongan);
        double beban = BIAYA_BEBAN[golongan];
        double denda = bulan * DENDA_PER_BULAN;
        double total = biayaAir + beban + BIAYA_ADMIN + denda;

        System.out.println(GREEN);
        System.out.println("========== RINCIAN TAGIHAN ============");
        System.out.println("Golongan        : " + NAMA_GOLONGAN[golongan]);
        System.out.printf("Pemakaian       : %.2f m3%n", pemakaian);
        System.out.println("Biaya air       : " + rupiah.format(biayaAir));
        System.out.println("Biaya beban     : " + rupiah.format(beban));
        System.out.println("Biaya admin     : " + rupiah.format(BIAYA_ADMIN));
        System.out.println("Denda (" + bulan + " bln)  : " + rupiah.format(denda));
        System.out.println("---------------------------------------");
        System.out.println("TOTAL TAGIHAN   : " + rupiah.format(total));
        System.out.println("=======================================");
        System.out.println(RESET);
    }

    // PEMBAYARAN DAN KEMBALIAN
    static void prosesPembayaran() {
        System.out.println(CYAN + "\n===== PEMBAYARAN TAGIHAN =====" + RESET);

        double tagihan = inputAngka("Total tagihan (Rp) : ");
        double bayar = inputAngka("Uang dibayar (Rp)  : ");

        System.out.println(GREEN);
        System.out.println("========== HASIL PEMBAYARAN ===========");
        System.out.println("Total tagihan : " + rupiah.format(tagihan));
        System.out.println("Uang dibayar  : " + rupiah.format(bayar));

        if (bayar > tagihan) {
            System.out.println("Kembalian     : " + rupiah.format(bayar - tagihan));
            System.out.println("Status        : LUNAS");
        } else if (bayar == tagihan) {
            System.out.println("Kembalian     : " + rupiah.format(0));
            System.out.println("Status        : LUNAS");
        } else {
            System.out.println("Kekurangan    : " + rupiah.format(tagihan - bayar));
            System.out.println("Status        : BELUM LUNAS");
        }

        System.out.println("=======================================");
        System.out.println(RESET);
    }

    // INFORMASI PROGRAM
    static void informasi() {
        System.out.println(CYAN);
        System.out.println("========== INFORMASI PROGRAM ==========");
        System.out.println(RESET);

        System.out.println("Nama Program : Kalkulator Tagihan PDAM");
        System.out.println("Versi        : Premium");
        System.out.println("Bahasa       : Java");
        System.out.println("Dibuat oleh  : Muhammad Rafi Raharsya");

        System.out.println("----------------------------------------");
        System.out.println("TARIF SIMULASI (Rp/m3):");
        for (int i = 0; i < TARIF.length; i++) {
            System.out.printf("%-13s: 0-10 m3 = %.0f | 11-20 m3 = %.0f | >20 m3 = %.0f%n",
                NAMA_GOLONGAN[i], TARIF[i][0], TARIF[i][1], TARIF[i][2]);
        }
        System.out.println("Biaya beban  : RT " + rupiah.format(BIAYA_BEBAN[0])
            + ", Niaga " + rupiah.format(BIAYA_BEBAN[1]));
        System.out.println("Biaya admin  : " + rupiah.format(BIAYA_ADMIN));
        System.out.println("Denda        : " + rupiah.format(DENDA_PER_BULAN) + " per bulan");

        System.out.println("----------------------------------------");
        System.out.println("RUMUS:");
        System.out.println("Pemakaian = Meter Akhir - Meter Awal");
        System.out.println("Biaya Air = Jumlah (Pemakaian per blok x Tarif blok)");
        System.out.println("Total     = Biaya Air + Beban + Admin + Denda");
        System.out.println("Kembalian = Uang Dibayar - Total Tagihan");
        System.out.println("----------------------------------------");
        System.out.println("Catatan: tarif di atas hanya simulasi, bukan tarif resmi PDAM.");
    }

    // JEDA MENU
    static void jeda() {
        System.out.println(YELLOW +
            "\nTekan ENTER untuk kembali ke menu..." + RESET);

        input.nextLine();
        input.nextLine();
    }
}
