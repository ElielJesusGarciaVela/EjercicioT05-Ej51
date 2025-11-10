public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numero = 0;
        while (!correcto){
            try{
                numero = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero (mayor que cero): "));
                correcto = (numero > 0)?true:false;
                if (!correcto)
                    System.out.println("Introduzca un número entero positivo mayor que cero.");
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número valido.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        long aux1 = numero * 10 + 1;
        long volteado = 0;
        boolean comido = false;
        while (aux1 > 0){
            volteado = (volteado * 10)+(aux1 % 10);
            aux1 /=10;
        }

        while (volteado > 1){
            if (volteado % 10 != 0 && volteado % 10 != 8)
                aux1 = (aux1 * 10)+(volteado % 10);
            else 
                comido = true;
            
            volteado /= 10;
        }
        if (comido == true)
            System.out.print("Después de haber sido comido por el gusano numérico se quedan en "+aux1);
        else if (comido == false)
            System.out.print("El gusano numérocp no se ha comido ningún dígito.");
    }
}