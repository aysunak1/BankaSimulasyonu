public class VadesizHesap extends Hesap {

    public VadesizHesap(Musteri musteri, double ilkBakiye) {
        super(musteri, ilkBakiye);
    }

    @Override
    public void faizHesapla() {
        // Vadesiz hesapta faiz yok: örnek olarak bilgilendirme yapalım.
        System.out.println("Vadesiz hesaplarda faiz uygulanmaz.");
    }

    @Override
    public String getHesapTuru() {
        return "Vadesiz Hesap";
    }
}