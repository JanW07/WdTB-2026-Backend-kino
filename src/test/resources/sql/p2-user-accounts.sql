-- Dane uzupełniające data.sql, wczytywane tylko dla testów P2 użytkowników.
insert into user_account (email, display_name, role, created_at) values
    ('p2.multiple@example.test', 'P2 wiele rezerwacji', 'USER', current_timestamp),
    ('p2.no-reservations@example.test', 'P2 bez rezerwacji', 'USER', current_timestamp);

-- Dwie rezerwacje CONFIRMED tego samego użytkownika sprawdzają brak duplikatów.
insert into reservation (status, created_at, user_id, screening_id)
select 'CONFIRMED', current_timestamp, u.id, (select min(id) from screening)
from user_account u where u.email = 'p2.multiple@example.test';

insert into reservation (status, created_at, user_id, screening_id)
select 'CONFIRMED', current_timestamp, u.id, (select min(id) from screening)
from user_account u where u.email = 'p2.multiple@example.test';

-- Ten sam użytkownik powinien być też uwzględniony przy wyszukiwaniu PENDING.
insert into reservation (status, created_at, user_id, screening_id)
select 'PENDING', current_timestamp, u.id, (select min(id) from screening)
from user_account u where u.email = 'p2.multiple@example.test';
