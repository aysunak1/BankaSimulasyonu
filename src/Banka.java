import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Banka {
    private final List<Hesap> hesaplar = new ArrayList<>();

    public void hesapAc(Hesap h) {
        hesaplar.add(h);
        System.out.println("Hesap açıldı: " + h);
    }

    public boolean hesapKapat(String musteriNo) {
        Optional<Hesap> hedef = hesaplar.stream()
                .filter(h -> h.getMusteri().getMusteriNo().equals(musteriNo))
                .findFirst();
        if (hedef.isPresent()) {
            hesaplar.remove(hedef.get());
            System.out.println("Hesap kapatıldı: " + hedef.get());
            return true;
        }
        System.out.println("Müşteri no bulunamadı.");
        return false;
    }

    public Hesap hesapBul(String musteriNo) {
        return hesaplar.stream()
                .filter(h -> h.getMusteri().getMusteriNo().equals(musteriNo))
                .findFirst()
                .orElse(null);
    }

    public void hesaplariListele() {
        if (hesaplar.isEmpty()) {
            System.out.println("Kayıtlı hesap yok.");
            return;
        }
        System.out.println("=== Hesap Listesi ===");
        hesaplar.forEach(System.out::println);
    }
}
