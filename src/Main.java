import java.util.Scanner;
public class Main {
    static void sum(int a,int b){
        int result = a + b;
        System.out.println("Sonuc="+result);
    }
    static void minus(int a,int b){
        int result = a - b;
        System.out.println("Sonuc="+result);
    }
    static void times(int a,int b){
        int result = a * b;
        System.out.println("Sonuc="+result);
    }

    static void divided(int a,int b){
       if(b == 0){
           System.out.println("ikinci sayi 0'dan farkli olmali!");
       }
       int result = a/b;
        System.out.println("Sonuc="+result);
    }
    static void power(int a,int b){
        int result=1;
        for (int i= 1; i<= b ; i++){
           result *= a;
        }
        System.out.println("Sonuc="+result);
    }

    static void mod(int a,int b){
        int result = a % b;
        System.out.println("Sonuc="+result);
    }

    static void calc(int a,int b){
        int alan = a*b;
        int cevre = 2* (a+b);
        System.out.println("Sonuc=" + "\tcevre="+ cevre+"\nalan="+ alan);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String menu = "1- Toplama İşlemi\n"
                + "2- Çıkarma İşlemi\n"
                + "3- Çarpma İşlemi\n"
                + "4- Bölme işlemi\n"
                + "5- Üslü Sayı Hesaplama\n"
                + "6- Mod Alma\n"
                + "7- Dikdörtgen Alan ve Çevre Hesabı\n"
                + "0- Çıkış Yap";

        while (true){
            System.out.println(menu);
            System.out.print("yapmak istediginiz islemi giriniz:");
            int select =scan.nextInt();

            if(select == 0){
                System.out.println("güle güle");
                break;}

            System.out.print("1. sayiyi giriniz:");
            int a=scan.nextInt();

            System.out.print("2. sayiyi giriniz:");
            int b=scan.nextInt();


            switch (select){
                case 1:
                    sum(a,b);
                    break;

                case 2:
                    minus(a,b);
                    break;

                case 3:
                    times(a,b);
                    break;

                case 4:
                    divided(a,b);
                    break;

                case 5:
                    power(a,b);
                    break;

                case 6:
                    mod(a,b);
                    break;

                case 7:
                    calc(a,b);
                    break;

                default:
                    System.out.println("gecerli bir islem giriniz!!");
            }
            System.out.println("---------------");
        }

    }
}