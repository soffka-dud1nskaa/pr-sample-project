CREATE SCHEMA IF NOT EXISTS study;

CREATE TABLE IF NOT EXISTS study.music (
    id INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

MERGE INTO study.music (id, name) KEY(id) VALUES
(1, 'Bohemian Rhapsody'),
(2, 'Yesterday'),
(3, 'Imagine'),
(4, 'Hotel California'),
(5, 'Nothing Else Matters'),
(6, 'Smells Like Teen Spirit'),
(7, 'Perfect'),
(8, 'Believer'),
(9, 'Shape of You'),
(10, 'Numb');