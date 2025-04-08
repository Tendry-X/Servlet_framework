create table Departement(
    ID_Departement INT,
    nom VARCHAR(15)
);

create table user(
    username VARCHAR(15),
    password VARCHAR(15)
);

-- Création de la base de données (si elle n'existe pas)


-- Table prevision
CREATE TABLE prevision (
    id_prevision INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(100) NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    CONSTRAINT chk_dates CHECK (date_fin > date_debut)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table depense
CREATE TABLE depense (
    id_depense INT AUTO_INCREMENT PRIMARY KEY,
    id_prevision INT,
    libelle VARCHAR(100) NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    date_depense DATE NOT NULL,
    categorie VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_prevision) REFERENCES prevision(id_prevision) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table etat
CREATE TABLE etat (
    id_etat INT AUTO_INCREMENT PRIMARY KEY,
    mois YEAR NOT NULL,
    annee INT NOT NULL,
    total_prevu DECIMAL(12,2) NOT NULL,
    total_depense DECIMAL(12,2) NOT NULL,
    solde DECIMAL(12,2) GENERATED ALWAYS AS (total_prevu - total_depense) STORED,
    UNIQUE KEY unique_mois_annee (mois, annee)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insertion de données de test
INSERT INTO prevision (libelle, montant, date_debut, date_fin, description) VALUES
('Budget alimentation', 500.00, '2023-01-01', '2023-01-31', 'Courses alimentaires du mois'),
('Budget transport', 200.00, '2023-01-01', '2023-01-31', 'Essence et transports en commun');

INSERT INTO depense (id_prevision, libelle, montant, date_depense, categorie, mode_paiement) VALUES
(1, 'Supermarché', 85.50, '2023-01-05', 'Alimentation', 'Carte'),
(1, 'Boulangerie', 12.30, '2023-01-07', 'Alimentation', 'Espèces'),
(2, 'Essence', 45.00, '2023-01-10', 'Transport', 'Carte');

INSERT INTO etat (mois, annee, total_prevu, total_depense, commentaires) VALUES
(1, 2023, 700.00, 142.80, 'Premier mois de suivi budgétaire');