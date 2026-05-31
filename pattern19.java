public class pattern19 {
    public static void main(String[] args) {
    int n=5;
    int y;
      for(int i=1;i<=n;i++){
         for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            y=1;
            for(int j=1;j<=i;j++){
                System.out.print(y+"");
                y++;
            }
            y=i-1;
             for(int j=1;j<=i-1;j++){
                System.out.print(y);
                y--;
            }
            System.out.println();
        }
}
}

