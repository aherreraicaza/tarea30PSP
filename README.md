Tarea 30

Explicación del programa

El programa tiene un servidor y un cliente que se comunican por TCP en el puerto 5002 para jugar a adivinar un número del 1 al 100.

El servidor permite que varios clientes jueguen a la vez usando ExecutorService con un pool fijo de 10 hilos, y cada cliente tiene su propio número secreto y su propio contador de intentos. Antes de empezar a jugar hay que identificarse enviando HOLA seguido del nombre; si se envía otra cosa antes, el servidor responde ERR Identifícate con HOLA.

También se ha añadido la clase Record con dos métodos synchronized para guardar y consultar el récord compartido entre todos los clientes. En Servidor se crea un único objeto Record que se pasa a cada ManejadorCliente. Cuando un cliente acierta se actualiza el récord si ha tardado menos intentos, y con RECORD se puede consultar en cualquier momento.

Prueba con nc localhost 5002 y dos clientes

Consola del servidor:

![Servidor](capturas/servidor.png)

Cliente 1:

![Cliente 1](capturas/cliente1.png)

Cliente 2:

![Cliente 2](capturas/cliente2.png)
