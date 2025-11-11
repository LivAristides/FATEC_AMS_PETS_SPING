-- Inserindo donos
INSERT INTO TBL_OWNER (NAME, PHONE, EMAIL) VALUES ('Ana Souza', '11987654321', 'ana.souza@email.com');
INSERT INTO TBL_OWNER (NAME, PHONE, EMAIL) VALUES ('Bruno Lima', '21998765432', 'bruno.lima@email.com');
INSERT INTO TBL_OWNER (NAME, PHONE, EMAIL) VALUES ('Carla Mendes', '31999887766', 'carla.mendes@email.com');

-- Inserindo pets
INSERT INTO TBL_PET (NAME, ESPECIE, RACA, IDADE, PESO) VALUES ('Rex', 'Cachorro', 'Labrador', 5, 30.5);
INSERT INTO TBL_PET (NAME, ESPECIE, RACA, IDADE, PESO) VALUES ('Mia', 'Gato', 'Siamês', 3, 4.2);
INSERT INTO TBL_PET (NAME, ESPECIE, RACA, IDADE, PESO) VALUES ('Bob', 'Cachorro', 'Poodle', 2, 8.0);

-- Inserindo relacionamentos pet-owner (ManyToMany)
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (1, 1); -- Rex - Ana
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (1, 2); -- Rex - Bruno
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (2, 1); -- Mia - Ana
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (2, 3); -- Mia - Carla
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (3, 2); -- Bob - Bruno
INSERT INTO TBL_PET_OWNER (PET_ID, OWNER_ID) VALUES (3, 3); -- Bob - Carla
