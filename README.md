
## ⚙️ Funcionalidades

### 🔐 Autenticación

- Endpoint: `POST /login`
- Cuerpo: JSON con `login` y `password`
- Retorna: Token JWT válido

### 📌 CRUD de Tópicos

- `POST /topicos`  
  Crear un nuevo tópico (requiere token)

- `GET /topicos`  
  Listar todos los tópicos

- `GET /topicos/{id}`  
  Detalle de un tópico por ID

- `PUT /topicos/{id}`  
  Actualizar un tópico existente

- `DELETE /topicos/{id}`  
  Eliminar un tópico por ID

### 🧪 Validaciones

- Todos los campos son obligatorios
- No se permiten títulos y mensajes duplicados
- Validación con `@Valid` en controladores

### 🧾 Modelo de datos

**Tópico:**

- `id` (Long)
- `titulo` (String)
- `mensaje` (String)
- `fechaCreacion` (LocalDateTime)
- `status` (enum: NO_RESPONDIDO, NO_SOLUCIONADO, SOLUCIONADO, CERRADO)
- `autor` (Usuario)
- `curso` (Curso)

**Usuario:**

- `id`
- `login`
- `password` (encriptada)

**Curso:**

- `id`
- `nombre`
- `categoria`

## 🚀 Cómo ejecutar (sin conexión real a la base)

> No es necesario ejecutar MySQL, pero el código está preparado para hacerlo.

1. Clona el repositorio  
   `git clone https://github.com/tuusuario/forohub.git`

2. Abre el proyecto en IntelliJ

3. Asegúrate de tener instalado Maven y JDK 17+

4. Ejecuta la clase `ForoApplication`

5. Prueba con Postman o Insomnia

## 🛠 Configuración en `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true

# JWT
api.security.secret=mi_clave_secreta


## ⚙️ Funcionalidades

### 🔐 Autenticación

- Endpoint: `POST /login`
- Cuerpo: JSON con `login` y `password`
- Retorna: Token JWT válido

### 📌 CRUD de Tópicos

- `POST /topicos`  
  Crear un nuevo tópico (requiere token)

- `GET /topicos`  
  Listar todos los tópicos

- `GET /topicos/{id}`  
  Detalle de un tópico por ID

- `PUT /topicos/{id}`  
  Actualizar un tópico existente

- `DELETE /topicos/{id}`  
  Eliminar un tópico por ID

### 🧪 Validaciones

- Todos los campos son obligatorios
- No se permiten títulos y mensajes duplicados
- Validación con `@Valid` en controladores

### 🧾 Modelo de datos

**Tópico:**

- `id` (Long)
- `titulo` (String)
- `mensaje` (String)
- `fechaCreacion` (LocalDateTime)
- `status` (enum: NO_RESPONDIDO, NO_SOLUCIONADO, SOLUCIONADO, CERRADO)
- `autor` (Usuario)
- `curso` (Curso)

**Usuario:**

- `id`
- `login`
- `password` (encriptada)

**Curso:**

- `id`
- `nombre`
- `categoria`

## 🚀 Cómo ejecutar (sin conexión real a la base)

> No es necesario ejecutar MySQL, pero el código está preparado para hacerlo.

1. Clona el repositorio  
   `git clone https://github.com/tuusuario/forohub.git`

2. Abre el proyecto en IntelliJ

3. Asegúrate de tener instalado Maven y JDK 17+

4. Ejecuta la clase `ForoApplication`

5. Prueba con Postman o Insomnia

## 🛠 Configuración en `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true

# JWT
api.security.secret=mi_clave_secreta
