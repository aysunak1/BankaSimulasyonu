import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Banka banka = new Banka();

    public static void main(String[] args) {
        System.out.println("Banka Simülasyonuna Hoş Geldiniz!");
        int secim;
        do {
            menuYaz();
            secim = sayiAl("Seçiminiz: ");
            switch (secim) {
                case 1 -> hesapAc();
                case 2 -> paraYatir();
                case 3 -> paraCek();
                case 4 -> bakiyeGoster();
                case 5 -> banka.hesaplariListele();
                case 6 -> faizUygula();
                case 7 -> hesapKapat();
                case 0 -> System.out.println("Çıkış yapılıyor...");
                default -> System.out.println("Geçersiz seçim.");
            }
        } while (secim != 0);
    }

    private static void menuYaz() {
        System.out.println("""
                
                === MENÜ ===
                1- Hesap Aç
                2- Para Yatır
                3- Para Çek
                4- Bakiye Görüntüle
                5- Hesapları Listele
                6- Faiz Uygula (Vadeli)
                7- Hesap Kapat
                0- Çıkış
                """);
    }

    private static void hesapAc() {
        System.out.print("Ad: ");
        String ad = sc.nextLine().trim();
        System.out.print("Soyad: ");
        String soyad = sc.nextLine().trim();
        System.out.print("Müşteri No: ");
        String musteriNo = sc.nextLine().trim();

        System.out.print("Hesap türü (1-Vadesiz, 2-Vadeli): ");
        int tur = sayiAl(null);

        double ilkBakiye = paraAl("İlk bakiye: ");

        Musteri m = new Musteri(ad, soyad, musteriNo);
        switch (tur) {
            case 1 -> banka.hesapAc(new VadesizHesap(m, ilkBakiye));
            case 2 -> banka.hesapAc(new VadeliHesap(m, ilkBakiye));
            default -> System.out.println("Geçersiz tür.");
        }
    }

    private static void paraYatir() {
        String no = strAl("Müşteri No: ");
        Hesap h = banka.hesapBul(no);
        if (h == null) { System.out.println("Hesap bulunamadı."); return; }
        double miktar = paraAl("Yatırılacak miktar: ");
        h.paraYatir(miktar);
    }

    private static void paraCek() {
        String no = strAl("Müşteri No: ");
        Hesap h = banka.hesapBul(no);
        if (h == null) { System.out.println("Hesap bulunamadı."); return; }
        double miktar = paraAl("Çekilecek miktar: ");
        h.paraCek(miktar);
    }

    private static void bakiyeGoster() {
        String no = strAl("Müşteri No: ");
        Hesap h = banka.hesapBul(no);
        if (h == null) { System.out.println("Hesap bulunamadı."); return; }
        System.out.println("Bakiye: " + h.getBakiye() + " TL");
    }

    private static void faizUygula() {
        String no = strAl("Müşteri No: ");
        Hesap h = banka.hesapBul(no);
        if (h == null) { System.out.println("Hesap bulunamadı."); return; }
        h.faizHesapla();
    }

    private static void hesapKapat() {
        String no = strAl("Müşteri No: ");
        banka.hesapKapat(no);
    }

    private static int sayiAl(String prompt) {
        while (true) {
            try {
                if (prompt != null) System.out.print(prompt);
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
            }
        }
    }

    private static double paraAl(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                double d = Double.parseDouble(s.trim());
                if (d < 0) throw new IllegalArgumentException();
                return d;
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir miktar giriniz (>= 0).");
            }
        }
    }

    private static String strAl(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
