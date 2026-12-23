
-- SQL entries that corresponds to testinfra.TestBeans

insert into movie(id, title, duration, rating) values
    (1, 'Decapitron', INTERVAL '96' MINUTE, 'DEFAULT'),
    (2, 'Tremors', INTERVAL '96' MINUTE, 'HIGH'),
    (3, 'Halloween', INTERVAL '91' MINUTE, 'HIGHEST'),
    (4, 'The Mist', INTERVAL '126' MINUTE, 'DEFAULT'); -- Note : that one is not planned in a session


insert into movie_session(id, movie_id, theater, day_name, start_time, rating) values
    (1, 1, 'ESPACE_LAC', 'THURSDAY', '10:00:00', 'NEVER'),
    (2, 1, 'MCL', 'SATURDAY', '17:25:00', 'DEFAULT'),
    (3, 3, 'CASINO', 'SUNDAY', '11:15:00', 'DEFAULT'),
    (4, 2, 'PARADISO', 'FRIDAY', '13:30:00', 'MANDATORY');


insert into other_activity(id, day_name, start_time, end_time, description, rating) values
    (1, 'THURSDAY', '19:00:00', '21:00:00', 'Géromoise', 'MANDATORY'),
    (2, 'SATURDAY', '20:00:00', '21:30:00', 'Soupe aux Choux', 'DEFAULT');
