import java.util.Scanner;

class Accessories16 {
String name16;
String category16;
int price16;
int sold16;
int stock16;

Accessories16(){
}

Accessories16(String name16, String category16, int price16, int sold16, int stock16) {
this.name16 = name16;
this.category16 = category16;
this.price16 = price16;
this.sold16 = sold16;
this.stock16 = stock16;
}

void display16(){
    System.out.println("Name    : " + name16);
    System.out.println("Category: " + category16);
    System.out.println("price   : " + price16);
    System.out.println("sold    : " + sold16);
    System.out.println("stock   : " + stock16);
    System.out.println("----------------------------");
}

int calculateTotalSales16() {
    return price16 * sold16;
}

void checkStock16(){
    if (stock16 > 5){
        System.out.println(name16 + " : many stock");
    } else {
        System.out.println(name16 + " : limited stock");
    }
}

}

public class Accessoris16 {
    public static void main(String[] args) {
        
        Scanner input16 = new Scanner(System.in);

        Accessories16[] data16 = new Accessories16[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Input Accessories " + (i + 1));

            System.out.println("Name : ");
            String name16 = input16.nextLine();

            System.out.println("Category : ");
            String category16 = input16.nextLine();

            System.out.println("price : ");
            int price16 = input16.nextInt();

            System.out.println("sold : ");
            int sold16 = input16.nextInt();

            System.out.println("Stock : ");
            int stock16 = input16.nextInt();
            input16.nextLine();

            data16[i] = new Accessories16(name16, category16, price16, sold16, stock16);
            System.out.println();
        }

        System.out.println("=== Accessories Data ===");

        int totalSales16 = 0;

        for (int i = 0; i < 5; i++) {
            data16[i].display16();
            totalSales16 += data16[i].calculateTotalSales16();

        }

        System.out.println("Total Sales : " + totalSales16);

        System.out.println("=== Stock Information ===");
        for (int i = 0; i < 5; i++){
            data16[i].checkStock16();

        }

        int cheapestIndex16 = 0;

        for ( int i = 0; i < 5; i++){
            if (data16[i].price16 < data16[cheapestIndex16].price16){
                cheapestIndex16 = i;

            }
        }

        System.out.println("=== Cheapest Accessories ===");
        data16[cheapestIndex16].display16();

    }

}   

