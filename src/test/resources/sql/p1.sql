-- Dodatkowe seanse dla testu P1 (kolejność seansów filmu 'Diuna: Część druga', movie_id = 1)
insert into screening (starts_at, price, status, language, movie_id, hall_id) values
    ('2026-11-01 15:00:00', 28.00, 'SCHEDULED', 'PL', 1, 1),
    ('2026-11-03 19:00:00', 30.00, 'SCHEDULED', 'EN', 1, 2);
