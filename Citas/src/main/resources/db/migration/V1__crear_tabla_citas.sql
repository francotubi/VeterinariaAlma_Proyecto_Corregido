CREATE TABLE citas (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       paciente_id BIGINT NOT NULL,
                       fecha_cita DATE NOT NULL,
                       hora_cita TIME NOT NULL,
                       motivo VARCHAR(255),
                       estado VARCHAR(50) DEFAULT 'PROGRAMADA'
);