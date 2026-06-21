CREATE TABLE cita_detalles (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               cita_id BIGINT NOT NULL,
                               producto_id BIGINT NOT NULL,
                               cantidad INT NOT NULL,
                               indicaciones VARCHAR(255),
                               FOREIGN KEY (cita_id) REFERENCES citas(id)
);