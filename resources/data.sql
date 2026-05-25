INSERT INTO users (id, username, password_hash, name, role, active)
VALUES (
  1,
  'admin',
  '$2b$10$5ysgXZUJi7MkJWhEhFcZTObGe18G1G.0rnXkewEtXq6ebVx1qpjYW',
  'Administrador',
  'ADMIN',
  TRUE
);

INSERT INTO users (id, username, password_hash, name, role, active)
VALUES (
  2,
  'inactivo',
  '$2b$10$5ysgXZUJi7MkJWhEhFcZTObGe18G1G.0rnXkewEtXq6ebVx1qpjYW',
  'Usuario Inactivo',
  'USER',
  FALSE
);

INSERT INTO users (id, username, password_hash, name, role, active)
VALUES (
  3,
  'ronal',
  '$2b$10$5ysgXZUJi7MkJWhEhFcZTObGe18G1G.0rnXkewEtXq6ebVx1qpjYW',
  'Usuario Inactivo',
  'USER',
  FALSE
);
