import java.util.Scanner;

public class HAVADURUMU {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true){

            menuGoster();
            String secim = scanner.nextLine();

            if (secim.equals("0")){
                System.out.println("Programdan çıkılıyor...");
                break;
            }
            else if (secim.equals("1")) {
                havaDurumuSorgula(scanner);
            }
            else if (secim.equals("2")) {
                sehirleriListele();
            }
            else{
                System.out.println("GEÇERSİZ SEÇİM !!!");
            }
        }

        scanner.close();
    }


    public static void menuGoster() {
        System.out.println("\n=== HAVA DURUMU SİSTEMİ ===");
        System.out.println("1- Hava Durumunu Sorgula");
        System.out.println("2- Şehirleri Listele");
        System.out.println("0- Çıkış");
        System.out.print("Seçiminiz: ");
    }


    public static void havaDurumuSorgula(Scanner scanner) {

        System.out.print("Şehir giriniz: ");
        String sehir = scanner.nextLine();

        if (sehir.equalsIgnoreCase("istanbul")){
            System.out.println("15 derece- güneşli");
        }
        else if (sehir.equalsIgnoreCase("izmir")) {
            System.out.println("10 derece-bulutlu");
        }
        else if (sehir.equalsIgnoreCase("ankara")) {
            System.out.println("18 derece parçalı bulutlu");
        }
        else{
            System.out.println("ŞEHİR BULUNAMADI");
        }
    }

    public static void sehirleriListele() {
        System.out.println("Mevcut şehirler:");
        System.out.println("- İstanbul");
        System.out.println("- Ankara");
        System.out.println("- İzmir");
    }
}
