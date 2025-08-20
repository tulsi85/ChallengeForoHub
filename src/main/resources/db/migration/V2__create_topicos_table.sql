CREATE TABLE topicos (
                         id BIGSERIAL PRIMARY KEY,
                         titulo VARCHAR(200) NOT NULL,
                         mensaje TEXT NOT NULL,
                         fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         status VARCHAR(50) NOT NULL DEFAULT 'ACTIVO',
                         autor_id BIGINT NOT NULL,
                         curso VARCHAR(100) NOT NULL,

                         CONSTRAINT fk_topicos_autor FOREIGN KEY (autor_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

CREATE INDEX idx_topicos_autor_id ON topicos(autor_id);
CREATE INDEX idx_topicos_curso ON topicos(curso);
CREATE INDEX idx_topicos_status ON topicos(status);
CREATE INDEX idx_topicos_fecha_creacion ON topicos(fecha_creacion);

CREATE UNIQUE INDEX idx_topicos_titulo_mensaje ON topicos(titulo, mensaje);