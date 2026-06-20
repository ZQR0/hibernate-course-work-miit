insert into camp_schema.camps (camp_name, location_address)
values
('Подснежник', 'г.Сочи'),
('Silent Hill', 'г.Саратов'),
('Жемчужина Зауралья', 'г.Курган'),
('IT-Camp', 'г.Казань'),
('Чебаркуль', 'г.Чебаркуль');



insert into camp_schema.housing (camp_id, comfort_level, price, housing_type, condition, busyness)
values
(1, 5, 100.00, 'Тент', 'Убрано, немного разбито окно на втором этаже', false),
(2, 4, 200.00, 'Коттедж', 'Идеальное состояние', true),
(3, 1, 50.00, 'Барак', 'Самый убитый дом, который можно встретить', false),
(4, 5, 500.00, 'Особняк', 'Бассейн почищен, есть листва на земле', true),
(5, 4, 75.00, 'Общежитие', 'Жить можно', false);



insert into camp_schema.inventory (housing_id, sleeping_bags, bikes, bed_linen)
values
(1, 4, 4, 2),
(2, 2, 20, 15),
(3, 1, 1000, 100),
(4, 15, 17, 1900),
(5, 10, 2, 2);



insert into camp_schema.service(housing_id, price, type)
values
(4, 400.99, 'Массаж'),
(2, 99.99, 'Гриль-бар'),
(1, 999.99, 'Бесплатные обеды'),
(5, 99.99, 'Тараканы'),
(3, 299.99, 'Уборка');



insert into camp_schema.guests (last_name, first_name, patronymic, passport_series, passport_number, balance)
values
('Речкалов', 'Ярослав', 'Иванович', '4619', '713342', 46.99),
('Гарри', 'Поттер', 'Алексеевич', '1111', '222222', 4000.90),
('Пушкин', 'Александр', 'Сергеевич', '4231', '124356', 500000.99),
('Олегов', 'Дарвидонт', 'Николаевич', '1290', '567823', 30.99),
('Роналдо', 'Криштиану', 'Дмитриевич', '5931', '629063', 7743.99);


insert into camp_schema.rents (housing_id, guest_id, price, rent_date, leaving_date, payed)
values
(1, 1, 3999.99, '2026-04-08', '2026-05-08', true),
(2, 2, 999.99, '2027-03-21', '2027-05-28', false),
(3, 3, 499.99, '2025-04-21', '2025-05-21', true),
(4, 4, 99.99, '2024-03-18', '2029-03-18', false),
(5, 5, 499.44, '2025-12-12', '2025-12-15', true);
