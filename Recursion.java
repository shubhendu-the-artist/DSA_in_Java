class Recursion {
    // Q1. Print numbers from 5 to 1
    public static void printNum(int n) {
        if (n == 0)
            return;
        System.out.print(n);
        printNum(n - 1);
    }

    // Q2. Print sum of First n natural numbers
    public static void printSum(int i, int n, int sum) {
        if (i == n) {
            sum += i;
            System.out.print(sum);
            return;
        }
        sum += i;
        printSum(i + 1, n, sum);

    }

    // Q3. Print factorial of a number n
    public static int fact(int n) {
        if (n == 1 || n == 0)
            return 1;
        return n * fact(n - 1);
    }

    // Q4. Print fibonacci sequence
    public static void fibonacci(int n, int a, int b) {
        if (n == 0)
            return;
        int c = a + b;
        System.out.print(c + "\t");
        fibonacci(n - 1, b, c);
    }

    // Q5. Print x^n (Stack height = n)
    public static int calculatePower(int x, int n) {
        if (n == 0)
            return 1;
        if (x == 0)
            return 0;
        return x * calculatePower(x, n - 1);
    }
    // Q6. Print x^n (Stack height = log n)
    public static int powerCalculate(int x,int n) {
        if (n == 0)
            return 1;
        if (x == 0)
            return 0;
        if (n%2 == 0) {
            return powerCalculate(x,n/2) * powerCalculate(x, n/2);
        }
        else {
            return powerCalculate(x, n/2)*powerCalculate(x, n/2)*x;
        }
    }
    public static void main(String[] args) {
        int ans;
        printNum(5);
        System.out.println();
        printSum(1, 5, 0);
        System.out.println();
        ans = fact(5);
        System.out.print(ans);
        System.out.println();
        fibonacci(6, 0, 1);
        System.out.println();
        ans = calculatePower(2, 5);
        System.out.println(ans);
        ans = powerCalculate(2, 5);
        System.out.println(ans);

    }
}