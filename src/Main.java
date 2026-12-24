import service.UretimThread;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    //*******************************************
    //********** KULLANİCİ *********************
    //********************************************


    try{
        while (true) {
            System.out.print("Şifre girin: ");
            String sifre = scanner.nextLine();
            try {
                personel.setSifre(sifre); // Hata burada fırlatılır
                break;                  // Başarılıysa döngüden çık
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Hata burada yakalanır
            }
        }
    }

    //**************************************************************
    //              URETIMTHREAD
    //****************************************
    Thread bant1 = new Thread(new UretimThread("Bant-1", "Elma", 150));
    Thread bant2 = new Thread(new UretimThread("Bant-2", "Portakal", 200));

    bant1.start();
    bant2.start();

// join(): İki bant da işini bitirmeden menünün devam etmesini bekler
    try {
        bant1.join();
        bant2.join();
    } catch (InterruptedException e) {
        System.out.println("Bekleme sırasında hata oluştu.");
    }
    System.out.println("Tüm üretim bantları çalışmasını bitirdi!");
}
