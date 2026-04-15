void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número para ver a tabuada");
    int numero = sc.nextInt();

    int contador = 1;

    IO.println("\n a Tabuada é:");

  while (contador <= 10) {

      IO.println( numero + "x" + contador + " = " + (numero * contador));


      contador++;

  }

    IO.println("A sua tabuada é : "+"\n" + numero + "sua tabuada esta pronta");


}

