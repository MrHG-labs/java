// Arrays en java
// Un array es una estructura de datos que permite almacenar una colección de elementos del mismo tipo.
void main() {
    // Declaración e inicialización de un array de enteros
    int[] numeros = {1, 2, 3, 4, 5};
    var colores = {"amarillo","azul","rojo"};

    // Acceso a los elementos del array
    IO.println(numeros[0]); // Imprime el primer elemento (1)
    IO.println(numeros[2]); // Imprime el tercer elemento (3)

    // Modificación de un elemento del array
    numeros[1] = 10; // Cambia el segundo elemento a 10
    IO.println(numeros[1]); // Imprime el nuevo valor del segundo elemento (10)

    // Longitud del array
    IO.println(numeros.length); // Imprime la longitud del array (5)

    // Eliminar un elemento del array (no es posible eliminar, pero se puede asignar un valor nulo o un valor por defecto)
    numeros[3] = 0; // Asigna el valor 0 al cuarto elemento
    IO.println(numeros[3]); // Imprime el valor del cuarto elemento (0)

    IO.println(numeros); // Imprime la referencia del array (no los elementos)
}