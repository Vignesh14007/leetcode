import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c=0;
        // code here
        for(int i=1;i<=n;i++){
            c+=i;
        }
        System.out.println(c);
    }
}