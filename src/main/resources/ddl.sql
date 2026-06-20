create table if not exists camp_schema.camps (
	id 				 INT generated always as identity primary key,
	camp_name 		 VARCHAR(100) unique not null,
	location_address VARCHAR(255) not null,

	constraint camp_name_length check(LENGTH(TRIM(camp_name)) > 0),
	constraint location_address_length check(length(TRIM(location_address)) > 0)
);

create table if not exists camp_schema.housing (
	id 				INT generated always as identity primary key,
	camp_id 		INT not null,
	comfort_level 	smallint not null,
	housing_type 	VARCHAR(50) not null default 'Вилла',
	condition 		VARCHAR(255),
	busyness 		BOOLEAN not null,

	constraint fk_camp_id foreign key (camp_id)
		references camp_schema.camps(id) on delete cascade,
	constraint comfort_level_bigger_than_zero check (comfort_level > 0),
	constraint comfort_level_lower_than_hundread CHECK(comfort_level <= 100),
	constraint housing_type_longer_than_zero check(length(TRIM(housing_type)) > 0),
	constraint condition_longer_than_zero check(length(TRIM(condition)) > 0)
);

create table if not exists camp_schema.inventory (
	id INT generated always as identity primary key,
	housing_id INT not null,
	sleeping_bags smallint not null,
	bikes smallint not null,
	bed_linen smallint not null,

	constraint fk_housing_id foreign key (housing_id)
		references camp_schema.housing(id) on delete cascade,
	constraint sleeping_bags_bigger_than_zero check(sleeping_bags >= 0),
	constraint bikes_bigger_than_zero check(bikes >= 0),
	constraint bed_linen_bigger_than_zero check(bed_linen >= 0)
);

create table if not exists camp_schema.service (
	id INT generated always as identity primary key,
	housing_id INT not null,
	price NUMERIC(10, 2) not null,
	type VARCHAR(100) not null default 'Лодка',

	constraint fk_housing_id foreign key (housing_id)
		references camp_schema.housing(id) on delete cascade,
	constraint price_bigger_than_zero check(price > 0),
	constraint type_bigger_than_zero check(length((trim(type))) > 0)
);

create table if not exists camp_schema.guests (
	id INT generated always as identity primary key,
	last_name VARCHAR(50) not null,
	first_name VARCHAR(50) not null,
	patronymic varchar(50),
	passport_series char(4) unique not null,
	passport_number char(6) unique not null,
	balance numeric(10,2) default 0 not null,

	constraint last_name_length_bigger_than_zero CHECK(LENGTH(TRIM(last_name)) > 0),
	constraint first_name_length_bigger_than_zero CHECK(LENGTH(TRIM(first_name)) > 0),
	constraint patronymic_name_length_bigger_than_zero CHECK(LENGTH(TRIM(last_name)) > 0),
	constraint passport_series_length_bigger_than_zero CHECK(LENGTH(TRIM(patronymic)) > 0),
	constraint passport_number_length_bigger_than_zero CHECK(LENGTH(TRIM(passport_number)) > 0),
	constraint balance_bigger_than_zero CHECK(balance >= 0)
);

create table if not exists camp_schema.rents (
	id INT generated always as identity primary key,
	housing_id INT,
	guest_id INT,
	price NUMERIC(10,2) not null,
	rent_date DATE not NULL,
	leaving_date DATE,
	payed BOOLEAN not null,

	constraint fk_housing_id foreign key (housing_id)
		references camp_schema.housing(id) on delete restrict,
	constraint fk_guest_id foreign key (guest_id)
		references camp_schema.guests(id) on delete restrict,
	constraint price_not_negative CHECK(price >= 0)
);