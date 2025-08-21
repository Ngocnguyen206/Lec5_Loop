
package Lec5_if;
import java.util.Scanner;
public class Ex12_PrimeNumberCheck { public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), ok = 1;
        if (n <= 1) ok = 0;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) { ok = 0; break; }
        System.out.println(ok == 1 ? "Nguyên tố" : "Không");
    }
}
    
}
