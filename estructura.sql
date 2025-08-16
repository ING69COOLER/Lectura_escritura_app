CREATE TABLE grupos (
    id SERIAL PRIMARY KEY,
    nombre_grupo VARCHAR(255) UNIQUE NOT NULL,
    contrasena VARCHAR(255),
    preguntas_correctas INTEGER DEFAULT 0
);

CREATE TABLE preguntas (
    id SERIAL PRIMARY KEY,
    pregunta VARCHAR(255) NOT NULL,
    pista VARCHAR(255),
    respuesta_a VARCHAR(255),
    respuesta_b VARCHAR(255),
    respuesta_c VARCHAR(255),
    respuesta_d VARCHAR(255),
    pregunta_correcta VARCHAR(255)
);

CREATE TABLE respuestas (
    id SERIAL PRIMARY KEY,
    id_pregunta INTEGER NOT NULL,
    id_grupo INTEGER NOT NULL,
    correcta BOOLEAN,
    CONSTRAINT fk_pregunta FOREIGN KEY (id_pregunta) REFERENCES preguntas(id),
    CONSTRAINT fk_grupo FOREIGN KEY (id_grupo) REFERENCES grupos(id),
    CONSTRAINT respuestas_unique UNIQUE (id_pregunta, id_grupo)
);
