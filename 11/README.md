# Hello World: AWS Lambda & Gateway Services en Java

**Autor:** Tomas Felipe Ramirez Alvarez

Este tutorial es una introducción práctica a la creación de microservicios con **AWS Lambda** y **AWS API Gateway** usando **Java**. Implementaremos un servicio REST que calcula el cuadrado de un número entero.

---

## 1. Crear el Servicio Web en Java

Inicializa un proyecto Java con Maven. El servicio principal contiene un método estático muy simple que recibe un número y devuelve su cuadrado:

```java
package co.edu.escuelaing.services;
 
public class MathServices {
    public static Integer square(Integer i){
        return i * i;
    }
}
```

Compila y empaqueta el proyecto para generar el archivo ejecutable (`.jar`):
```bash
mvn clean package
```

![Evidence 1 - Creación del Proyecto](src/imagenes/1.png)
![Evidence 2 - Compilación y Empaquetado](src/imagenes/2.png)

---

## 2. Configurar la Función AWS Lambda

Entra a tu consola de AWS Lambda y asegúrate de tener un rol con los permisos suficientes (como `LabRole` si eres de AWS Academy).

1. Crea una función "Desde cero" nombrandola `square` y seleccionando el entorno de ejecución `Java 8` o superior.
2. Sube tu archivo `.jar` generado.
3. En el campo **Handler**, configúralo para que apunte directamente a la ruta de tu paquete, clase y método:
   ```text
   co.edu.escuelaing.services.MathServices::square
   ```
   ![Configuración del Handler](src/imagenes/3.png)

4. Oprime **Guardar**. Luego, crea un evento de prueba en la pestaña **Test**. Borra el JSON por defecto e introduce un solo número entero (ej. `5`). Al ejecutar, deberías visualizar éxito de compilación.

   ![Prueba Lambda Exitosa](src/imagenes/4.png)

---

## 3. Configurar API Gateway

A continuación, expondremos nuestra función Lambda en Internet.

1. Abre el servicio **API Gateway**, crea una nueva **API REST** (tipo Regional) llamada `mathServices`.
   ![API Creada](src/imagenes/5.png)

2. Crea un **Método GET** y en el tipo de integración selecciona **Lambda Function**, enlazándolo con la función `square` recién creada.
   ![Configuración Integración Lambda](src/imagenes/6.png)
   ![Método GET Configurado](src/imagenes/7.png)

### Mapping de Parámetros
Como la función Java espera recibir directamente un número entero (y no un JSON completo), debes transformar el parámetro de la URL para que Lambda lo entienda:

1. Ve a **Method Request** y en *URL Query String Parameters* añade un parámetro llamado `value`.
2. Luego en **Integration Request**, dirígete a *Mapping Templates*, añade uno de tipo `application/json` y usa esta plantilla:
   ```velocity
   $input.params("value")
   ```
3. Realiza la prueba integrada de la plataforma enviando en `Query Strings` un valor de prueba (ej. `value=7`).  
   ![Prueba Gateway Integración](src/imagenes/8.png)
   ![Resultado Prueba Gateway](src/imagenes/9.png)

---

## 4. Despliegue y Prueba Final

Una vez verificado que todo funciona internamente a través del Gateway:

1. Ve al menú *Actions* -> **Deploy API**. Crea una nueva etapa nombrada `Beta` y sube tu proyecto.
   ![Deploy Gateway](src/imagenes/10.png)

2. AWS te proporcionará un enlace (*Invoke URL*). Tómalo y agrégale el parámetro definido en tu navegador web:  
   `https://[tu-id].execute-api.us-east-1.amazonaws.com/Beta?value=11`

   ![Resultado en el Navegador](src/imagenes/11.png)
   ![Configuraciones Adicionales 1](src/imagenes/12.png)
   ![Configuraciones Adicionales 2](src/imagenes/13.png)
   ![Evidencia Adicional Lambda](src/imagenes/14.png)
   ![Evidencia Adicional AWS](src/imagenes/15.png)

---

## 📌 Conclusiones

1. **Separación ágil de Lógica y Exposición:** AWS Lambda permite abstraer todo el tema de servidores de las manos del desarrollador para enfocarse puramente en la lógica (como un simple método `square(int)`). Mientras tanto, API Gateway centraliza y delega las políticas de seguridad y exposición estructurada del servicio a la red.
2. **Transformación Versátil de Peticiones:** Las *Mapping Templates* de API Gateway (basadas en Velocity Template Language - VTL) ofrecen una flexibilidad enorme para transformar respuestas HTTP crudas (Query Strings) en inputs simples o complejos sin tener que cargar la plataforma Java con librerías de mapeo HTTP preestablecidas por fuera de la nube.
3. **Escalabilidad y Cero Configuración Operativa (Serverless):** La combinación de Java y estos dos servicios nativos proporciona un diseño *Serverless*. Automáticamente escalará para soportar miles de llamadas de funciones matemáticas básicas y, en caso contrario, no cobrará ni tomará recursos dedicados el tiempo que nadie esté invocando la invocación web.
