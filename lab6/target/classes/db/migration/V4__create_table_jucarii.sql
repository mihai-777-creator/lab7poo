CREATE TABLE jucarii (
    id SERIAL PRIMARY KEY,
    categorie_id INT NOT NULL REFERENCES categorie(id),
    varsta_minima INT NOT NULL,
    tip VARCHAR(255) NOT NULL
);
