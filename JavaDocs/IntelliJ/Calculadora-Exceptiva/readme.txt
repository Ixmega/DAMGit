PARTE 1 - readme.txt
Se crea la excepción personalizada OperacionNoValidaException, que hereda de Exception y permite controlar las operaciones no permitidas. También se implementa la clase Calculadora, cuyo método calcular() realiza sumas, restas, multiplicaciones y divisiones. Si se introduce una operación inexistente, lanza la excepción personalizada. La división entre cero provoca una ArithmeticException.
En TestCalculadora se utiliza un menú por consola para introducir la operación y sus dos operandos. Se emplean bloques try-catch para gestionar las operaciones no válidas, las divisiones entre cero y los errores al introducir datos que no sean números enteros. También se permite repetir operaciones hasta que el usuario decida salir.

PARTE 2 - Preguntas
1. ¿Por qué OperacionNoValidaException hereda de Exception y no de RuntimeException?
Porque queremos que sea una excepción comprobada (checked), es decir, que nos obligue a contemplar la posibilidad de que se lance esa excepcion.

2. ¿Por qué el compilador obliga a capturarla o declararla?
Precisamente por eso, porque hereda de Exception, es decir, no podemos utilizar el método en el main sin comprobar que puede lanzarse esa excepción.

3. ¿Por qué no hace falta declarar ArithmeticException con throws?
Porque ArithmeticException hereda de RuntimeException, por lo que
es una excepción no comprobada (unchecked). No hay que anticiparla.

4. ¿Qué diferencia hay entre throw y throws?
throw se utiliza para lanzar una excepción concreta.
throws se utiliza en la declaración de un método para indicar qué excepciones puede lanzar.