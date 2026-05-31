# 🌿 FireWatch — Monitoramento de Desmatamento e Emissões de Carbono

API REST desenvolvida com **Spring Boot** para monitoramento de desmatamento e emissões de carbono, como parte da **Global Solution** da FIAP. A solução permite o cadastro e acompanhamento de regiões monitoradas, alertas de desmatamento, sensores de campo e registros de emissões de CO₂.

---

## 📋 Tema da Global Solution

**Ferramentas para monitoramento de desmatamento e emissões de carbono**

A plataforma FireWatch oferece uma API centralizada para que órgãos ambientais, pesquisadores e ONGs possam registrar e consultar dados sobre:

- Regiões sob monitoramento ambiental
- Sensores instalados em campo
- Alertas de desmatamento detectados
- Registros de emissões de carbono por região

---

## 🏗️ Arquitetura do Projeto

```
src/main/java/br/com/fiap/fireWatch/
├── config/             # Configurações (Swagger, ModelMapper, etc.)
├── controller/         # Controllers REST (uma por entidade)
├── dto/
│   ├── request/        # DTOs de entrada e validação
│   └── response/       # DTOs de saída
├── model/             # Entidades JPA (Persistência)
├── repository/         # Acesso ao banco de dados (Spring Data JPA)
└── service/            # Camada de regras de negócio
```

**Entidades principais:**
- `Regiao` — Região geográfica monitorada
- `Sensor` — Sensor instalado em uma região
- `AlertaDesmatamento` — Alerta gerado por detecção de desmatamento
- `EmissaoCarbono` — Registro de emissão de carbono

---

## ⚙️ Pré-requisitos

- **Java 17+**
- **Docker** ou **Docker Desktop** instalado e ativo

---

## 🐳 Subindo o Banco de Dados com Docker

O banco de dados está configurado para utilizar o usuário padrão `root` com a senha `root`, mapeado para criar automaticamente a base `firewatch`.

### Opção 1 — Docker Compose (Recomendado)

Na raiz do projeto (onde encontra-se o arquivo `docker-compose.yml`), execute o comando abaixo no terminal:

```bash
docker-compose up -d
```

O arquivo `docker-compose.yml` já está configurado com as credenciais corretas. O MySQL ficará disponível em `localhost:3306`.

### Opção 2 — Docker puro (sem Compose)

```bash
docker run -d \
  --name fireWatch-mysql \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=fireWatch \
  -p 3306:3306 \
  -d mysql:8.0 \
  mysql:8.0
```

> ⚠️ Aguarde cerca de 20–30 segundos após subir o container antes de iniciar a aplicação, para o MySQL terminar de inicializar.

---

## 🚀 Rodando a Aplicação Spring Boot

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/fireWatch.git
cd fireWatch
```

### 2. Suba o banco de dados

```bash
docker-compose up -d
```

### 3. Execute a aplicação

```bash
./mvn spring-boot:run
```

Ou, se preferir gerar o `.jar` primeiro:

```bash
./mvnw clean package -DskipTests
java -jar target/fireWatch-1.0.0.jar
```

A aplicação estará disponível em: **http://localhost:9000**

---

## 📄 Documentação da API (Swagger)

A API possui documentação totalmente interativa gerada de forma automatizada pelo OpenAPI/Swagger.

```
http://localhost:9000/
```

ou diretamente em:

```
http://localhost:9000/swagger-ui/index.html
```


## 🔧 Configuração do Banco de Dados

As configurações ficam em `src/main/resources/application.properties`:

```properties
spring.application.name=fireWatch
server.port=9000


spring.datasource.url=jdbc:mysql://localhost:3306/firewatch?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root


spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 🐋 Arquivo docker-compose.yml

```yaml
version: '3.8'
services:
  mysql:
    image: mysql:8.0
    container_name: fireWatch-mysql
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: firewatch
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql

volumes:
  mysql_data:
```

---

## 🛑 Encerrando o ambiente

Para parar o container do banco de dados:

```bash
docker-compose down
```

Para remover os dados persistidos também:

```bash
docker-compose down -v
```

---

## 👥 Equipe

| Nome | RM |
|------|----|
| Fabio Henrique Nardela | RM555537 |
| Gabriel Augusto Silva Cavalcante| RM557767 |
