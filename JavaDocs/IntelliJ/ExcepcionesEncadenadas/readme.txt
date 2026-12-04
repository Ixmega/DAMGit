PARTE 1 - readme.txt
Se crea la excepción personalizada ConfiguracionException, que hereda de Exception y cuenta con dos constructores: uno que recibe un mensaje y otro que también recibe una causa, permitiendo conservar la excepción original.
Se implementa la clase Configuracion, que contiene el método estático leerPuerto(). Este método convierte un texto a entero mediante Integer.parseInt() y comprueba que el puerto esté dentro del rango permitido, entre 1 y 65535. Si el texto no es un número entero, captura NumberFormatException y lanza ConfiguracionException conservando la excepción original como causa. Si el puerto está fuera de rango, lanza la excepción personalizada sin causa.
En MainConfiguracion se prueban tres casos: un puerto válido (8080), un texto que no representa un número (abc) y un puerto fuera del rango permitido (70000). Cuando se produce una excepción, se muestra su mensaje mediante getMessage(), su causa mediante getCause() y el tipo de la excepción original cuando existe.

PARTE 2 - Preguntas
1. ¿Qué es una excepción encadenada?
Es una excepción que contiene otra excepción como causa. Permite lanzar una excepción nueva y conservar el error original que provocó el problema.

2. ¿Para qué sirve getCause()?
Sirve para obtener la excepción original que provocó la excepción actual. Si no existe ninguna causa, devuelve null.

3. ¿Qué información perderíamos si lanzásemos una nueva excepción sin conservar la causa?
Perderíamos la información del error original, como el tipo de excepción y el motivo concreto por el que se produjo.

4. ¿Por qué ConfiguracionException es comprobada?
Porque hereda de Exception y no de RuntimeException. Por eso, Java obliga a capturarla mediante try-catch o declararla con throws en los métodos que puedan lanzarla.