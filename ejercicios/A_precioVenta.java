void main(){
    // datos de entrada
    var costoProduccion = IO.readln("Ingrese el valor de venta: ");
    // calcular los impuestos y el precio de venta
    var impuestos = Float.parseFloat(costoProduccion) * 18 / 100;
    var precioVenta = Float.parseFloat(costoProduccion) + impuestos;

    // salida de datos
    IO.println("Boleta de Venta");
    IO.println("======================");
    IO.println("Valor de Venta: $ "+ costoProduccion);
    IO.println("Impuestos: $ "+ impuestos);
    IO.println("-----------------------");
    IO.println("Precio de Venta: $ " + precioVenta);
    IO.println("======================");

}