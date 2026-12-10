# Prácticas de programación de servicios

Implementación en Java de tres servicios de red. Cada clase tiene un `main` independiente y acepta como primer argumento el host del servidor (por defecto, `localhost`).

## Compilar

Desde la raíz del proyecto:

```bash
mvn compile
```

También se pueden ejecutar las clases desde IntelliJ IDEA o desde la carpeta de clases compiladas:

```bash
java -cp target/classes practicas.red.eco.ServidorEco
java -cp target/classes practicas.red.eco.ClienteEco localhost
java -cp target/classes practicas.red.calc.ServidorCalc
java -cp target/classes practicas.red.calc.ClienteCalc localhost
java -cp target/classes practicas.red.chat.ServidorChat
java -cp target/classes practicas.red.chat.ClienteChat localhost
```

Arranca primero el servidor correspondiente en una terminal y después uno o más clientes en terminales separadas. La calculadora usa UDP en el puerto **5001** y el chat TCP en el **5002** para poder ejecutarse a la vez que el eco TCP, que utiliza el puerto requerido **5000**.

## Práctica 1: eco TCP

`ServidorEco` acepta clientes secuencialmente en el puerto 5000, informa de la dirección y el puerto remoto, y responde con `[n chars] TEXTO_EN_MAYÚSCULAS`. `ClienteEco` lee líneas de teclado. Al recibir `FIN` (sin distinguir mayúsculas), el servidor contesta y cierra la conexión del cliente; el cliente cierra sus recursos.

## Práctica 2: calculadora UDP

`ClienteCalc` ofrece un menú interactivo y espera como máximo **3 segundos** cada respuesta. El protocolo es `OPERACION;OPERANDO1;OPERANDO2`, con `SUMA`, `RESTA`, `MULT` o `DIV`. Las respuestas son `OK;resultado` o `ERROR;descripcion`. El servidor escucha en UDP 5001.

## Práctica 3: chat TCP concurrente

`ServidorChat` escucha en TCP 5002 y crea un hilo por conexión. La colección de clientes usa `ConcurrentHashMap.newKeySet()` y el envío a cada cliente se sincroniza. El primer mensaje debe ser `NICK;nombre`. Los mensajes se retransmiten como `[nombre]: mensaje`; `/salir` desconecta al cliente. `ClienteChat` usa un hilo de lectura y el hilo principal para teclado y envío.

## Capturas para la entrega

Guarda en `capturas/` capturas reales de la ejecución: una con servidor y cliente de eco (incluyendo `FIN`), otra con la calculadora y sus respuestas, y otra del chat con **tres clientes simultáneos**, incluyendo un cliente `nc`. Por ejemplo, en Linux:

```bash
nc localhost 5002
NICK;Linux
```

En otras dos terminales, inicia `ClienteChat` con otros nombres. Escribe mensajes desde los clientes para mostrar la difusión y usa `/salir` para mostrar la desconexión. El `nc` debe enviar su nick como primera línea, igual que los clientes Java.
