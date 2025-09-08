# Rest Assured - API Automation Project

Proyecto de automatización de pruebas para la API pública **Swagger Petstore** usando **Java + RestAssured + TestNG**.

## 🚀 Tecnologías utilizadas
- **Java**
- **Maven**
- **RestAssured**
- **TestNG**
- **Lombok**
- **Jackson**

## 📌 Funcionalidades cubiertas
Se implementaron pruebas automatizadas para los siguientes endpoints de la Petstore API:

1. **Crear usuario**  
   - `POST /v2/user`  
   - Valida la creación correcta de un nuevo usuario.

2. **Login de usuario**  
   - `GET /v2/user/login?username={username}&password={password}`  
   - Valida que un usuario existente pueda autenticarse y obtener un `sessionId`.

3. **Listar mascotas disponibles**  
   - `GET /v2/pet/findByStatus?status=available`  
   - Valida que todas las mascotas obtenidas tengan estado `"available"`.

4. **Consultar mascota específica**  
   - `GET /v2/pet/{petId}`  
   - Valida la consulta de los datos de una mascota puntual.

5. **Crear orden de compra**  
   - `POST /v2/store/order`  
   - Valida que se pueda generar una orden de compra para una mascota.

6. **Logout de usuario**  
   - `GET /v2/user/logout`  
   - Valida que el logout devuelva un mensaje de confirmación.

## 📂 Estructura del proyecto

src

└── test

├── java

│ ├── config -> Configuración

│ ├── model -> Modelos

│ ├── request -> RequestBuilder para manejar requests

│ └── tests -> Casos de prueba con TestNG

└── resources

  └── config.properties -> Variables de entorno (baseUrl, apiKey)
  

## 🔬 Pruebas ejecutadas

<img width="1726" height="789" alt="image" src="https://github.com/user-attachments/assets/7bd4aa3e-3bff-4161-9efa-0254f8fdd8b5" />


