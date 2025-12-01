public class Main {
    public static void main(String[] args) {
        System.out.println("Buena suerte cracks!");
    }

    //El programa deberá calucular el importe de la matrúcla de un alumno. La cuota de matricula serán 60€.
    //El primer parámetro será el número de asignaturas a matricularse del alumno.
    //El sgundo parámetro será la edad del alumno. Si es mayor  igual que 35 tendrá un 20€ de desc.
    //Y si es mayor o igual que 50, desc. 40%.
    //Cualquier otro caso no tendrá desc.
    public static double getPrice(int num, int age) {

        //Precio base, cada unidad cuesta 60€
        double result = num * 60;
        if (age >= 50) {
            //Aplica el desc. del 40%
            result = result * 0.6;
        } else if (age < 50 && age >= 35) {
            //Aplica el descuento del 20%
            result = result * 0.8;
        }
        return result;
    }


    //A este método se le pasa como parámetros un array de números.
    //Debes devolver la multiplicación de todos los números del array.
    public static int getTotalMul(int[] array) {

        //Inicializamos multiplicación en 1 porque es el neutro multiplicativo
        int mult = 1;
        //Recorremos todo el array
        for (int i = 0; i < array.length; i++) {
            //En cada iteración multiplicamos el valor actual del array
            mult = mult * array[i];
        }
        return mult;
    }


    //El método recibe como parámetro un array.
    //Debes devolver otro array que soo contenga los números pares.
    public static int[] getEvenArray(int[] array) {

        //Contamos cuántos números pares hay
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            //Es par si su resto al dividir por 2 es cero
            if (array[i] % 2 == 0) {
                count++;
            }
        }
        //Creamos un nuevo array del tamaño exacto necesario
        int[] array2 = new int[count];
        //Índice para ir llenando el nevo array
        int j = 0;
        //Copiamos únicamente los pares
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                //Añadims el número pat al nuevo array
                array2[j] = array[i];
                //Avanzamos la posción
                j++;
            }
        }
        //Devolvemos el array formado solo por números pares
        return array2;
    }


    //Recibe 2 arrays de números, array1 y array2.
    //Tienes que devolver un array que contenga ambos arrays.
    //Recuerda que el array que devuelvas deberá ser igual de largo que la suma de ambos arrays.
    //Por otro lado, siemre deberá ir primero el array 1 y después el array2, nunca al revés.
    public static int[] mergeArrays(int[] array1, int[] array2) {

        //Creamos un nuevo array cuyo tamaño sea la suma de ambos
        int[] result = new int[array1.length + array2.length];
        //Copiamos array1 en las primeras posiciones
        for (int i = 0; i < array1.length; i++) {
            result[i] = array1[i];
        }
        //Copaimos el array2 a continuación del primero
        for (int i = 0; i < array2.length; i++) {
            //Empezaos donde terminó array1
            result[i + array1.length] = array2[i];
        }
        //Devolvemos el array ya unido
        return result;
    }


    //Recibimos una matriz como parámetro.
    //Debes comprobar que todos los números de la matriz son primos.
    //Si es así, se devuelve un true.
    //Si, por lo contrario, hay algún numero que no sea primo, se devolverá false.
    //Puede recibir matrices no cuadradas (con un numero de filsa y columnas distintos).
    public static boolean isPrimeMatrix(int[][] matrix) {

        //Recorremos todas las filas
        for (int i = 0; i < matrix.length; i++) {
            //Recorremos todas las columnas
            for (int j = 0; j < matrix[0].length; j++) {
                //Para cada número probamos si tiene divisores
                for (int k = 2; k < matrix[i][j]; k++) {
                    //Si encontramos un divisor, el número NO es primo
                    if (matrix[i][j] % k == 0) {
                        return false; //La matriz NO es de números primos
                    }
                }
            }
        }
        //Si ningún número tuvo divisores, todos son primos
        return true;
    }


    //Se recibe una matriz como parámetro.
    //Debes recorrer la diagonal secundaria y devolver el número más grande.
    //Se da por hecho que la matriz es cuadrada.
    public static int getMaxInvertedDiagonal(int[][] matrix) {

        //Inicializamos con un valor real de la diagonal(garantiza que bg empiezamo con un valor válido)
        int big = matrix[0][matrix.length - 1];
        //Recorremos el resto de la diagonal
        for (int i = 0; i < matrix.length; i++) {
            //Calculamos la columna inversa
            int value = matrix[i][matrix.length - 1 - i];
            //Comparamos y actualizamos si es necesario
            if (value > big){
                big = value;
            }
        }
        //Devolvemos el máximo
        return big;
    }
}
