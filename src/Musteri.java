public class Musteri {
    private final String ad;
    private final String soyad;
    private final String musteriNo;

    public Musteri(String ad, String soyad, String musteriNo) {
        this.ad = ad;
        this.soyad = soyad;
        this.musteriNo = musteriNo;
    }

    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getMusteriNo() { return musteriNo; }

    public void musteriBilgileriniGoster() {
        System.out.println("Müşteri: " + ad + " " + soyad + " | No: " + musteriNo);
    }

    @Override
    public String toString() {
        return ad + " " + soyad + " (No: " + musteriNo + ")";
    }
}