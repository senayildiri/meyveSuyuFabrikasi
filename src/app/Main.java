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
    UretimThread.sayaclariSifirla();

    Thread bant1 = new Thread(new UretimThread("Bant-1 (Elma Hatti)", "Elma", 120.0));
    Thread bant2 = new Thread(new UretimThread("Bant-2 (Portakal Hatti)", "Portakal", 80.0));

    bant1.start();
    bant2.start();

    try {
        // Ana thread, iki bant da isini bitirene kadar bekler
        bant1.join();
        bant2.join();
    } catch (InterruptedException e) {
        System.out.println("Uretim simülasyonu beklenirken hata olustu.");
        Thread.currentThread().interrupt();
    }

    System.out.println("Tum bantlar bitti! Toplam islem: " + UretimThread.getTamamlananIslemSayisi()
            + " | Toplam islenen: " + UretimThread.getToplamIslenenKg() + " kg");}
