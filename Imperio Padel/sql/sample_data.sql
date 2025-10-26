USE imperiopadel;

INSERT INTO Socio (nombre, apellido, telefono, mail, estadoCuota) VALUES
('Juan',   'Pérez',  '3584298654', 'junacitoperez@gmail.com', 'al día'),
('María',  'Gómez',  '3584123478', 'margomez@gmail.com', 'al día'),
('Carlos', 'López',  '3584695248', 'carloslopez@hotmail.com', 'en mora');

INSERT INTO Torneo (nombre, tipo, fecha, categoria) VALUES
('Abierto Primavera', 'Americano',   CURDATE() + INTERVAL 7  DAY, 'Mixto'),
('Fecha Liga Local',  'Eliminación', CURDATE() + INTERVAL 14 DAY, 'A'),
('Torneo Nocturno',   'Americano',   CURDATE() + INTERVAL 21 DAY, 'B');
