public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la altura de la V (un número mayor o igual a 3): ");
        int altura=Integer.parseInt(System.console().readLine());
        for (int i=0;i<altura;i++){
            for (int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.print("***");
            for (int j=i;j<altura;j++){
                if(i<altura-1)
                System.out.print(" ");
            }
            for (int j=i;j<altura-2;j++){
                if(i<altura-2)
                System.out.print(" ");
            }
                System.out.print("***");
            
            System.out.println();

        }
    }
}
