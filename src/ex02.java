static void main() {

    IO.println("Digite um numero");

    Scanner sc = new Scanner (System.in);
    int num = sc.nextInt();


    while (num != 0){
if (num % 2 == 1){
            IO.println("Esse número é impar");
        }else{
            IO.println("Este número é par");

        }
        IO.println("Digite outro numero");
num = sc.nextInt();

        }


}
