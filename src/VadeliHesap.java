public class VadeliHesap extends Hesap {

    private static final double FAIZ_ORANI = 0.10;

    public VadeliHesap(Musteri musteri, double ilkBakiye) {
        super(musteri, ilkBakiye);
    }

    @Override
    public void faizHesapla() {
        double faiz = bakiye * FAIZ_ORANI;
        bakiye += faiz;
        System.out.println("%10 faiz uygulandı. Kazanç: " + faiz + " TL | Yeni bakiye: " + bakiye + " TL");
    }

    @Override
    public String getHesapTuru() {
        return "Vadeli Hesap";
    }
}