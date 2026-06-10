void main() {
    var n1 = IO.readln("Digite el primer número: "); // Se lee el primer número como una cadena de texto
    var n2 = IO.readln("Digite el segundo número: "); // Se lee el segundo número como una cadena de texto

    var suma = Integer.parseInt(n1) + Integer.parseInt(n2); // Se convierten las cadenas de texto a enteros y se suman
    IO.println("La suma de " + n1 + " y " + n2 + " es: " + suma);
}