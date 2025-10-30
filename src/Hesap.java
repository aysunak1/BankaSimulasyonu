public abstract class Hesap {
    protected final Musteri musteri;
    protected double bakiye;

    public Hesap(Musteri musteri, double ilkBakiye) {
        this.musteri = musteri;
        this.bakiye = Math.max(0, ilkBakiye);
    }

    public void paraYatir(double miktar) {
        if (miktar <= 0) {
            System.out.println("Geçersiz miktar.");
            return;
        }
        bakiye += miktar;
        System.out.println(miktar + " TL yatırıldı. Güncel bakiye: " + bakiye + " TL");
    }

    public void paraCek(double miktar) {
        if (miktar <= 0) {
            System.out.println("Geçersiz miktar.");
            return;
        }
        if (miktar > bakiye) {
            System.out.println("Yetersiz bakiye.");
            return;
        }
        bakiye -= miktar;
        System.out.println(miktar + " TL çekildi. Güncel bakiye: " + bakiye + " TL");
    }

    public double getBakiye() { return bakiye; }
    public Musteri getMusteri() { return musteri; }

    public abstract void faizHesapla();
    public abstract String getHesapTuru();

    @Override
    public String toString() {
        return getHesapTuru() + " | " + musteri + " | Bakiye: " + bakiye + " TL";
    }
}