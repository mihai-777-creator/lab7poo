CREATE TABLE electronice (
    id SERIAL PRIMARY KEY,
    categorie_id INT NOT NULL REFERENCES categorie(id),
    marca VARCHAR(255) NOT NULL,
    garantie_luni INT NOT NULL
);
