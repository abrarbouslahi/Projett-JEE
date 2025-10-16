SET search_path TO projet;

 
INSERT INTO utilisateur (pseudo, mot_de_passe, email, role)
VALUES
('admine', 'admin123', 'admin@gmail.fr', 'admin'),
('adh122', 'adh122', 'adh1@gmail.fr', 'user');


INSERT INTO parcelle (numero_parcelle, surface_m2) VALUES
(1, 20.0),
(2, 15.5),
(3, 30.25);
INSERT INTO reservation (utilisateur_id, parcelle_id, culture_nom, telephone)
VALUES
(2, 1, 'Tomates', '0611223344'),
(2, 2, 'Fraises', '0611223344'); (2, 2, 'Fraises', '0611223344');

