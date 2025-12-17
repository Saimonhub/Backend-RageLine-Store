
-- Limpiar tabla si es necesario
DELETE FROM usuario WHERE username = 'admin@rageline.cl';

-- Insertar Admin Oficial
-- Username: admin@rageline.cl
-- Password: (La que el usuario defina, por defecto usa '12345' para probar)
-- Rol: ADMIN
INSERT INTO usuario (username, password, rol, activo) VALUES ('admin@rageline.cl', '12345', 'ADMIN', true);

-- Insertar Cliente de prueba
INSERT INTO usuario (username, password, rol, activo) VALUES ('cliente', '12345', 'CLIENTE', true);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Volante Logitech G923',
 'TrueForce - Simulación de última generación',
 320000,
 20,
 'volantes',
 'volante_g923.webp'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Playseat Evolution',
 'Asiento de simulación ajustable',
 450000,
 20,
 'simuladores',
 'playseat_evolution.webp'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Pedales Thrustmaster T-LCM',
 'Pedales magnéticos de alta precisión',
 199000,
 20,
 'pedales',
 'pedales_thrustmaster.jpg'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Aston Martin F1 temporada 2024',
 'Aston Martin F1 temporada 2024 Fernando Alonso Livery Oficial',
 12000,
 20,
 'coleccionables',
 'aston_martin_f1_2024.jpg'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Visa CashApp F1',
 'Visa CashApp Isack Hadjar Temporada 2025 Rookie Livery Miami',
 8900,
 20,
 'coleccionables',
 'visa_cashapp_f1.webp'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Alpine F1 Gasly',
 'Auto F1 escala 1/41 Pierre Gasly Temporada 2024 Livery Oficial',
 9000,
 20,
 'coleccionables',
 'alpine_f1_gasly.webp'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Williams F1 1994',
 'F1 Temporada 1994 Nigel Mansell',
 9000,
 20,
 'coleccionables',
 'williams_f1_1994.webp'
);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
(
 'Volante Moza',
 'Volante Moza Tipo F1',
 189000,
 20,
 'volantes',
 'volante_moza_f1.png'
);




