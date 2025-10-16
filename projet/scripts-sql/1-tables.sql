SET search_path TO projet;


-- Schéma

DROP SCHEMA IF EXISTS projet CASCADE;
CREATE SCHEMA projet;


-- Tables



-- ===========================
--   SCRIPT DE CREATION DES TABLES
--   Projet : MaBoutique / Potager Collaboratif
--   Base de données : PostgreSQL
-- ===========================

-- Suppression si existantes (ordre inverse des dépendances)
DROP TABLE IF EXISTS paiement CASCADE;
DROP TABLE IF EXISTS reservation CASCADE;
DROP TABLE IF EXISTS culture_parcelle CASCADE;
DROP TABLE IF EXISTS culture CASCADE;
DROP TABLE IF EXISTS parcelle CASCADE;
DROP TABLE IF EXISTS adherent CASCADE;
DROP TABLE IF EXISTS utilisateur CASCADE;

-- ===========================
-- Table UTILISATEUR
-- ===========================
CREATE TABLE utilisateur (
    id SERIAL PRIMARY KEY,
    pseudo VARCHAR(50) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE,
    role VARCHAR(20) DEFAULT 'ADHERENT'
);



-- ===========================
-- Table PARCELLE
-- ===========================
CREATE TABLE parcelle (
    id SERIAL PRIMARY KEY,
    numero_parcelle INT NOT NULL UNIQUE,
    surface_m2 DECIMAL(10,2) NOT NULL
);




-- ===========================
-- Table RESERVATION
-- ===========================
CREATE TABLE reservation (
    id SERIAL PRIMARY KEY,                         -- Identifiant unique de la réservation
    utilisateur_id INT NOT NULL,                   -- Lien vers la table utilisateur
    parcelle_id INT NOT NULL,                      -- Lien vers la table parcelle
    culture_nom VARCHAR(100) NOT NULL,             -- Nom de la culture (tomates, salades, fraises…)
    telephone VARCHAR(20),                         -- Numéro de contact pour l'utilisateur
    date_reservation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  -- Date automatique de réservation

    -- Clés étrangères
    CONSTRAINT fk_reservation_utilisateur
        FOREIGN KEY (utilisateur_id)
        REFERENCES utilisateur(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_reservation_parcelle
        FOREIGN KEY (parcelle_id)
        REFERENCES parcelle(id)
        ON DELETE CASCADE
);


-- ===========================
-- Table PAIEMENT
-- ===========================
CREATE TABLE paiement (
    id SERIAL PRIMARY KEY,
    utilisateur_id INT REFERENCES utilisateur(id) ON DELETE CASCADE,
    montant NUMERIC(10,2) NOT NULL,
    date_paiement DATE DEFAULT CURRENT_DATE
);




