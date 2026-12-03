INSERT INTO [Type] (naziv) VALUES ('CPU');
INSERT INTO [Type] (naziv) VALUES ('GPU');
INSERT INTO [Type] (naziv) VALUES ('MBO');
INSERT INTO [Type] (naziv) VALUES ('RAM');
INSERT INTO [Type] (naziv) VALUES ('STORAGE');
INSERT INTO [Type] (naziv) VALUES ('OTHER');

INSERT INTO Hardware (naziv, sifra, cijena, type_id, kolicina)
VALUES ('AMD Ryzen 5 5600', 'CPU001', 150.00, (SELECT id FROM [Type] WHERE naziv = 'CPU'), 10);

INSERT INTO Hardware (naziv, sifra, cijena, type_id, kolicina)
VALUES ('NVIDIA RTX 4060', 'GPU001', 320.00, (SELECT id FROM [Type] WHERE naziv = 'GPU'), 5);

INSERT INTO Hardware (naziv, sifra, cijena, type_id, kolicina)
VALUES ('Kingston Fury 16GB', 'RAM001', 65.00, (SELECT id FROM [Type] WHERE naziv = 'RAM'), 20);

INSERT INTO Hardware (naziv, sifra, cijena, type_id, kolicina)
VALUES ('Samsung SSD 1TB', 'SSD001', 90.00, (SELECT id FROM [Type] WHERE naziv = 'STORAGE'), 8);