package util;

public class Validaciones {

    public static boolean validarDni(String dni) {
        if (dni == null) {
            return false;
        }
        return dni.matches("\\d{8}");
    }

    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }
    
    public static boolean validarCantidad(int cantidad) {
        return cantidad > 0;
    }
}
