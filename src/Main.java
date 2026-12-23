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
}
