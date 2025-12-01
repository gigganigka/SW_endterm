CREATE TABLE t_costumer(
    id bigserial primary key,
    name varchar(255),
    email varchar(255)
);
CREATE TABLE t_gallery(
  id bigserial primary key,
  name varchar(255),
    author varchar(255),
    year int
);
CREATE TABLE t_booking(
    id bigserial primary key,
    tickets int not null,
    price double precision not null,
    costumer_id bigint references t_costumer(id)
);
CREATE TABLE booking_gallery(
  booking_id bigint not null references t_booking(id),
    gallery_id bigint not null references t_gallery(id),
    primary key(booking_id,gallery_id)
);

ALTER TABLE t_gallery
    ALTER COLUMN id TYPE BIGINT;

ALTER TABLE t_customer
    ALTER COLUMN id TYPE BIGINT;

ALTER TABLE t_booking
    DROP CONSTRAINT IF EXISTS fk_customer_on_booking;

ALTER TABLE t_booking
    ALTER COLUMN customer_id TYPE BIGINT;

ALTER TABLE t_booking
    ADD CONSTRAINT fk_customer_on_booking FOREIGN KEY (customer_id) REFERENCES t_customer(id);


ALTER TABLE booking_gallery
    DROP CONSTRAINT IF EXISTS fk_booking_gallery_on_gallery;

ALTER TABLE booking_gallery
    DROP CONSTRAINT IF EXISTS fk_booking_gallery_on_booking;

ALTER TABLE booking_gallery
    ALTER COLUMN gallery_id TYPE BIGINT;

ALTER TABLE booking_gallery
    ALTER COLUMN booking_id TYPE BIGINT;

ALTER TABLE booking_gallery
    ADD CONSTRAINT fk_booking_gallery_on_gallery FOREIGN KEY (gallery_id) REFERENCES t_gallery(id);

ALTER TABLE booking_gallery
    ADD CONSTRAINT fk_booking_gallery_on_booking FOREIGN KEY (booking_id) REFERENCES t_booking(id);