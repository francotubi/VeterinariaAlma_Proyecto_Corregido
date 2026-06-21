-- 1. Tabla de Dueños (Clientes)
CREATE TABLE clientes (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          rut VARCHAR(20) UNIQUE,
                          telefono VARCHAR(20),
                          email VARCHAR(100)
);

-- 2. Tabla de Mascotas (Pacientes)
CREATE TABLE pacientes (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           especie VARCHAR(50),
                           raza VARCHAR(50),
                           edad INT,
                           cliente_id BIGINT,
                           CONSTRAINT fk_cliente_paciente FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE
);