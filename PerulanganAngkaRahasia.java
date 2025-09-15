import java.util. Scanner;

public class PerulanganAngkaRahasia{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int AngkaRahasia=13;
        int angka;

        do{
            System.out.println("Masukkan angka yang anda tebak");
            angka = input.nextInt();

        }while (angka != AngkaRahasia);
        System.out.println("Tebakan anda benar "+AngkaRahasia);

    }
    
        

}
