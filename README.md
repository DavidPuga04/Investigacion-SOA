BikeStore Async v1.0

Descripción general:

BikeStore Async es una aplicación Java desarrollada como ejemplo de arquitectura orientada a servicios (SOA) y procesamiento asíncrono de pedidos.
El objetivo del proyecto es simular el flujo de una tienda en línea donde los pedidos se procesan de manera independiente mediante productores y consumidores.

Aunque en un entorno real se usaría RabbitMQ como bróker de mensajería, en esta simulación se emula el comportamiento de los mensajes dentro del propio código, para evitar problemas de instalación y configuración.

Funcionalidad principal:

Cliente realiza un pedido:
El cliente envía una solicitud de orden al endpoint correspondiente.

OrderController:
Convierte la solicitud del cliente en un mensaje JSON y lo envía al “bróker simulado”.

Workers (consumidores):

PaymentWorker simula el cobro con tarjeta.

EmailWorker simula el envío de una notificación por correo.

Todo este proceso se ejecuta de forma asíncrona, imitando un entorno distribuido sin requerir un servidor RabbitMQ.

Cómo ejecutar el proyecto:

1. Requisitos previos

--Java JDK 22 o superior instalado

--Maven configurado correctamente en el sistema

--Postman (para realizar las pruebas de los endpoints)

2. Clonar el repositorio
--https://github.com/DavidPuga04/Investigacion-SOA.git

3. Ejecutar la aplicación
Click en BikeStoreAsyncApplication y Run.

4. Probar el sistema: En Postman

--Abre Postman

--Método: POST

--URL: http://localhost:8080/api/orders

5. Pestaña “Headers”:

--Agrega una nueva fila:

--Key: Content-Type

--Value: application/json
Esto le dice a la API que el cuerpo que vas a enviar es un JSON.

6. Pestaña “Body”:

--Selecciona la opción “raw”.

--En el menú desplegable a la derecha de “Text”, selecciona JSON.

--Escribe un cuerpo como este:

{
  "customerName": "David Puga",
  "product": "Bicicleta de montaña",
  "amount": 1500.50
}

7. Presiona "Send":

--Deberías obtener una respuesta parecida a esta:

"Orden recibida y enviada al broker con ID: 3f5b1f2a-8e21-4d2f-bc13-fb8247b12a56"


--Y en la consola de IntelliJ deberías ver algo como:

Publicando mensaje al broker: 3f5b1f2a-8e21-4d2f-bc13-fb8247b12a56

PaymentWorker iniciado...

Procesando pago de: David Puga

Pago exitoso para orden: 3f5b1f2a-8e21-4d2f-bc13-fb8247b12a56

EmailWorker revisando pagos completados...

8. En una segunda ejecución:

--En la consola de IntelliJ deberías ver algo como:

Publicando mensaje al broker: 7f1b23ab-9a1b-4e3d-8bfa-c9b4f7d6d8a0

Procesando pago de: David Puga
 
Fallo intento #1 para 7f1b23ab-9a1b-4e3d-8bfa-c9b4f7d6d8a0

Fallo intento #2 para 7f1b23ab-9a1b-4e3d-8bfa-c9b4f7d6d8a0

Fallo intento #3 para 7f1b23ab-9a1b-4e3d-8bfa-c9b4f7d6d8a0

Enviando a DLQ: 7f1b23ab-9a1b-4e3d-8bfa-c9b4f7d6d8a0

Eso significa que el pago falló 3 veces seguidas y fue enviado a la Dead Letter Queue (DLQ).

9. Notas finales

P.D. 1:
Se utilizó Postman para realizar las pruebas de los pagos y de los fallos simulados del sistema.

P.D. 2:
El trabajo se desarrolló como una simulación, ya que RabbitMQ no pudo instalarse correctamente.
Por ello, se implementó un bróker simulado en Java (BrokerService) para replicar su comportamiento interno.
