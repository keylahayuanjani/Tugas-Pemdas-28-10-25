import java.util.Scanner;

public class tugasPemdas2 {
    public static void main (String[]args){
    Scanner input = new Scanner (System.in);
        System.out.println("1. Menghitung luas persegi");
        System.out.println("2. Menghitung luas persegi panjang");
        System.out.println("3. Menghitung luas segitiga");
        System.out.println("4. Menghitung luas lingkaran"); 

        System.out.print("Masukan pilihan anda :");
        int pilihan=input.nextInt();

        do {
            switch (pilihan) {
            
            case 1:luasPersegi();break;
            
            case 2:luasPersegi();break;

            case 3:luasSegitiga();break;

            case 4:luasLingkaran();break;
        
            default:
                break;
            }

        }
        while (pilihan != 5); {
        System.out.println("Apakah anda ingin mengulang? ");
        }
        
    }

    public static void luasPersegi(){
    Scanner input = new Scanner (System.in);

    System.out.println("Menghitung luas persegi");
    System.out.print("Masukan nilai s:");
    int s=input.nextInt();
    int luasPersegi= s*s;
    }

    public static void luasPersegi(int s){
    Scanner input = new Scanner (System.in);

    System.out.println("Menghitung luas persegi");
    System.out.print("Masukan nilai l:");
    int l=input.nextInt();
    int luasPersegi= s*l;
    }

    public static void luasSegitiga(){
    Scanner input = new Scanner (System.in);

    System.out.println("Menghitung luas segitiga");
    System.out.print("Masukan nilai alas :");
    int aSegitiga=input.nextInt();
    System.out.print("Masukan nilai tinggi :");
    int tSegitiga=input.nextInt();
    int luasSegitiga=aSegitiga*tSegitiga;
    }

    public static void luasLingkaran(){
    Scanner input = new Scanner (System.in);
   
    System.out.println("Mengitung luas lingkrang");
    System.out.println("Masukan nilai r :");
    int r=input.nextInt();
    double luasLingkaran =3.14*r*r;
                
    }

}
