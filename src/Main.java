import java.util.Scanner;

/*public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("san: ");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("Zhup");
        } else {
            System.out.println("Tak");
        }
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("birinshi san: ");
        int a = input.nextInt();

        System.out.print("ekinshi san: ");
        int b = input.nextInt();

        int min;
        if (a < b) {
            min = a;
        } else {
            min = b;
        }
        System.out.println("2 sannyn kishisi: " + min);
    }
}
*/
/*public class Main3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("N:");
        int N = input.nextInt();

        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum = sum + i;
        }

        System.out.println("kosyndysy: " + sum);
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("N: ");
        int N = input.nextInt();

        long fact = 1;

        for (int i = 1; i <= N; i++) {
            fact = fact * i;
        }

        System.out.println(N + fact);
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Zhol engiz: ");
        String text = input.nextLine();

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
                    ch == 'ә' || ch == 'ө' || ch == 'ү' || ch == 'і' || ch == 'ұ' || ch == 'ы' ||
                    ch == 'Ә' || ch == 'Ө' || ch == 'Ү' || ch == 'І' || ch == 'Ұ' || ch == 'Ы') {
                count++;
            }
        }

        System.out.println("dausty aripterdin sany " + count);
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("zhol engiz: ");
        String text = input.nextLine();

        StringBuilder sb = new StringBuilder(text);
        sb.reverse();

        System.out.println("keri zhol: " + sb);
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        int max = Integer.MIN_VALUE;
        for (String s : arr) {
            int num = Integer.parseInt(s);
            if (num > max) max = num;
        }

        System.out.println("" + max);
    }
}*/


/*public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        int sum = 0;
        for (String s : arr) {
            sum += Integer.parseInt(s);
        }

        System.out.println(" " + sum);
    }
}*/

/*public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        System.out.print(" ");
        int x = sc.nextInt();

        boolean found = false;

        for (String s : arr) {
            if (Integer.parseInt(s) == x) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(x + " массивтің ішінде бар.");
        } else {
            System.out.println(x + " массивтің ішінде жоқ.");
        }
    }
}*/

/*public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}*/
