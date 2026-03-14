public class Task {
    public static void main(String[] args) {

        int num = 1;

        for (int i = 1; i <= 5; i++) { // rows
            for (int j = 1; j <= i; j++) { // numbers in each row
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}

// OR as per Java 25 version to avoid boiler plate code

//  void main(){
// int num = 1;

// for(int i = 1;i<=5;i++)
// { // rows
//     for (int j = 1; j <= i; j++) { // numbers in each row
//         IO.print(num + " ");
//         num++;
//     }
//     IO.println();
// }
// }

/*
 * Output:
 * 1
 * 2 3
 * 4 5 6
 * 7 8 9 10
 * 11 12 13 14 15
 */