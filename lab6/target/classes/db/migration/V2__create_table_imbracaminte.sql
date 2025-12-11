CREATE TABLE imbracaminte (
    id SERIAL PRIMARY KEY,
    categorie_id INT NOT NULL REFERENCES categorie(id),
    marime VARCHAR(50) NOT NULL,
    material VARCHAR(255) NOT NULL,
    pret VARCHAR(255) NOT NULL
);
