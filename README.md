Tarea 29

Explicación del programa

El programa tiene un servidor y un cliente que se comunican por TCP en el puerto 5002 para jugar a adivinar un número del 1 al 100.

El servidor permite que varios clientes jueguen a la vez, cada uno con su propio número secreto y su propio contador de intentos. Para manejar los clientes se utiliza ExecutorService con un pool fijo de 10 hilos en vez de crear un Thread nuevo por cada conexión, así se reutilizan los hilos y se limita el número de conexiones activas.

Cuando un cliente acierta, el servidor muestra los intentos y genera otro número nuevo. Si se escribe ADIOS se cierra la conexión con el mensaje OK Hasta luego, y si se introduce algo que no sea un número entre 1 y 100 responde con un error.

Prueba con dos clientes a la vez

Consola del servidor:

Esperando en el puerto 5002  
[Cliente 1] Conectado  
[Cliente 1] 40  
[Cliente 2] Conectado  
[Cliente 2] 40  
[Cliente 1] 28  
[Cliente 1] 14  
[Cliente 2] 80  
[Cliente 2] 70  
[Cliente 1] 17  
[Cliente 1] 23  
[Cliente 2] 50  
[Cliente 1] 26  
[Cliente 1] Acertó en 6 intentos  
[Cliente 1] ADIOS  
[Cliente 1] Conexión cerrada  
[Cliente 2] 60  
[Cliente 2] 65  
[Cliente 2] 67  
[Cliente 2] 68  
[Cliente 2] 69  
[Cliente 2] Acertó en 9 intentos  
[Cliente 2] ADIOS  
[Cliente 2] Conexión cerrada

Consola del cliente 1:

Adivina un número del 1 al 100. Escribe ADIOS para salir.  
40  
MENOR  
28  
MENOR  
14  
MAYOR  
17  
MAYOR  
23  
MAYOR  
26  
ACIERTO en 6 intentos  
ADIOS  
OK Hasta luego

Consola del cliente 2:

Adivina un número del 1 al 100. Escribe ADIOS para salir.  
40  
MAYOR  
80  
MENOR  
70  
MENOR  
50  
MAYOR  
60  
MAYOR  
65  
MAYOR  
67  
MAYOR  
68  
MAYOR  
69  
ACIERTO en 9 intentos  
ADIOS  
OK Hasta luego
