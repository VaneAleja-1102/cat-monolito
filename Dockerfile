# --------- Etapa 1: build ---------
FROM rust:1.79 as builder

# Crear directorio de trabajo
WORKDIR /app

# Copiar archivos del proyecto
COPY Cargo.toml Cargo.lock ./
COPY src ./src

# Compilar en modo release
RUN cargo build --release

# --------- Etapa 2: imagen final ---------
FROM debian:bookworm-slim

# Instalar dependencias mínimas
RUN apt-get update && apt-get install -y ca-certificates && apt-get clean

# Crear usuario sin privilegios
RUN useradd -m appuser

WORKDIR /app

# Copiar binario compilado
COPY --from=builder /app/target/release/cat-monolito /app/cat-monolito

# Puerto que usa Axum
EXPOSE 3000

USER appuser

# Ejecutar la app
CMD ["./cat-monolito"]
