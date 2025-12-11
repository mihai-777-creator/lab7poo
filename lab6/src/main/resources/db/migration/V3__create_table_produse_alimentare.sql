CREATE TABLE produse_alimentare (
    id SERIAL PRIMARY KEY,
    categorie_id INT NOT NULL REFERENCES categorie(id),
    data_expirare DATE NOT NULL,
    este_bio BOOLEAN NOT NULL
);
