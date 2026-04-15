void main() {
    Scanner sc = new Scanner (System.in);

    IO.println("Digite o valor desejado");
    int numerousuario = sc.nextInt();
    int resultado = 0;
    int contador = 0;

    while (contador <= numerousuario) {
        resultado = resultado + contador;
        contador++;

    }
    IO.println(resultado);

}



