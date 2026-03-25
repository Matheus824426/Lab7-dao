DROP TABLE IF EXISTS prontuario;
DROP TABLE IF EXISTS paciente;

CREATE TABLE paciente (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(255),
    data_nascimento DATE
);

CREATE TABLE prontuario (
    id SERIAL PRIMARY KEY,
    paciente_id INTEGER UNIQUE REFERENCES paciente(id),
    historico_medico TEXT
);
