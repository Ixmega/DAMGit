PARTE 1 - readme.txt
Se crea la excepción personalizada PrecioInvalidoException, que hereda de RuntimeException, por lo que es una excepción no comprobada (unchecked).
Se implementa la clase Articulo, que contiene los atributos privados nombre y precio. Incluye el método actualizarPrecio(), que comprueba que el nuevo precio no sea negativo y lanza PrecioInvalidoException si no cumple esta condición. Se permite establecer el precio a cero.
En MainArticulo se crea un artículo y se realizan distintas pruebas, actualizando su precio a un valor positivo, a cero y a un valor negativo. En este último caso se captura la excepción y se muestra su mensaje.

PARTE 2 - Preguntas
1. ¿Por qué PrecioInvalidoException hereda de RuntimeException?
Porque queremos que sea una excepción no comprobada (unchecked). No obliga a capturarla con try-catch ni a declararla con throws.

2. ¿Qué diferencia hay con OperacionNoValidaException?
PrecioInvalidoException es unchecked y no obliga a gestionar la excepción
OperacionNoValidaException es checked y obliga a capturarla o declararla

3. ¿Cuándo conviene una excepción comprobada en lugar de una no comprobada?
Cuando queremos obligarnos a gestionar un error que puede esperarse y como recuperarse de él, como una operacion no permitida o un problema al acceder a un recurso externo.

4. ¿Por qué validar el precio dentro de actualizarPrecio() y no solo en la clase de prueba?
Porque así garantizamos que el precio nunca se actualice con un valor negativo, independientemente de desde dónde se llame al método. La validación debe estar dentro de la propia clase para proteger sus datos.