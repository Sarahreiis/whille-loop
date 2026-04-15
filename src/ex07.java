void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número para ver seu fatorial: ");
    int numero = sc.nextInt();

    int fatorial = 1;
    int contador = numero;

    // Enquanto o contador for maior que 0, continuamos multiplicando
    while (contador > 0) {
        fatorial = fatorial * contador;
        contador = contador - 1; // Diminui 1 do contador a cada repetição
    }

    IO.println("O resultado de " + numero + "! é = " + fatorial);

    sc .close();
}