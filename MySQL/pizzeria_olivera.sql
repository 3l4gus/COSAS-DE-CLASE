CREATE DATABASE pizzeria_olivera;

USE pizzeria_olivera;

CREATE TABLE usuarios(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT check_tipo CHECK(tipo IN('propietario', 'cliente'))
);

CREATE TABLE pizzas(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(8 ,2) NOT NULL,
    imagen VARCHAR(255),
    activa BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT check_precio CHECK(precio >=0)
);

CREATE TABLE pedidos(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_pizza INT NOT NULL,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cantidad INT NOT NULL,
    precio DECIMAL(8,2) NOT NULL,
    importe DECIMAL(8,2) NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'Pendiente',
    CONSTRAINT fk_pedidos_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id),
    CONSTRAINT fk_pedidos_pizza FOREIGN KEY (id_pizza) REFERENCES pizzas(id),
    CONSTRAINT check_cantidad CHECK (cantidad > 0)
);

INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo)
VALUES ('Agustin Olivera Osores', '3l4gu', 'agusolivera2002@gmail.com', '123', 'propietario', TRUE);

INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa) VALUES
('Margarita', 'Mozzarella, tomate y albahaca', 9.00, 'pizza_margarita.jpg', TRUE),
('Pepperoni', 'Mozzarella, pepperoni, tomate y albahaca', 10.50, 'pizza_pepperoni.jpg', TRUE),
('Cuatro quesos', 'Mozzarella, gorgonzola, parmesano, fontina y albahaca', 11.50, 'pizza_cuatro_quesos.jpg', TRUE),
('Seis quesos', 'Mozzarella, gorgonzola, parmesano, fontina, ricotta, asiago y albahaca', 12.50, 'pizza_seis_quesos.jpg', TRUE),
('Cabramelizada', 'Queso de cabra, mozzarella, cebolla caramelizada, miel y tomate', 13.00, 'pizza_cabramelizada.jpg', TRUE),
('Barbacoa', 'Mozzarella, salsa barbacoa, pollo a la parrila, cebolla morada y albahaca', 12.00, 'pizza_barbacoa.jpg', TRUE),
('Hawaiana', 'Mozzarella, jamón cocido, piña y albahaca', 11.50, 'pizza_hawaiana.jpg', TRUE),
('Jamón y queso', 'Mozzarella, jamón cocido, tomate y albahaca', 10.50, 'pizza_jamon_y_queso.jpg', TRUE),
('Carbonara', 'Mozzarella, parmesano, queso rallado, huevo, bacon y albahaca', 12.00, 'pizza_carbonara.jpg', TRUE),
('Jamón serrano', 'Mozzarella, jamón serrano, tomates cherry, tomateusuariousuario y rúcula', 12.00, 'pizza_jamon_serrano.jpg', TRUE),
('Pecado carnal', 'Mozzarella, pepperoni, carne de ternera, bacon, jamón cocido y albahaca', 13.00, 'pizza_pecado_carnal.jpg', TRUE),
('Olivera', 'Mozarella, jamón cocido, patatas fritas, huevos fritos, salsa cheddar y orégano', 14.00, 'pizza_olivera.jpg', TRUE);

SELECT * FROM usuarios;
