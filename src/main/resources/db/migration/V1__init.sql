create table app_users (
    id bigserial primary key,
    created_at timestamp not null,
    email varchar(120) not null unique,
    full_name varchar(150) not null,
    phone_number varchar(40) not null,
    preferred_channel varchar(20) not null,
    role varchar(20) not null,
    password_hash varchar(120) not null,
    balance numeric(19,0) not null
);

create table funds (
    id bigserial primary key,
    created_at timestamp not null,
    code varchar(80) not null unique,
    name varchar(120) not null,
    minimum_amount numeric(19,0) not null,
    category varchar(20) not null
);

create table fund_subscriptions (
    id bigserial primary key,
    created_at timestamp not null,
    user_id bigint not null references app_users(id),
    fund_id bigint not null references funds(id),
    active boolean not null,
    opened_at timestamp not null,
    closed_at timestamp null
);

create table fund_transactions (
    id bigserial primary key,
    created_at timestamp not null,
    transaction_id varchar(36) not null unique,
    user_id bigint not null references app_users(id),
    fund_id bigint not null references funds(id),
    type varchar(20) not null,
    amount numeric(19,0) not null,
    balance_before numeric(19,0) not null,
    balance_after numeric(19,0) not null
);

insert into funds (created_at, code, name, minimum_amount, category) values
    (now(), 'FPV_BTG_PACTUAL_RECAUDADORA', 'FPV_BTG_PACTUAL_RECAUDADORA', 75000, 'FPV'),
    (now(), 'FPV_BTG_PACTUAL_ECOPETROL', 'FPV_BTG_PACTUAL_ECOPETROL', 125000, 'FPV'),
    (now(), 'DEUDAPRIVADA', 'DEUDAPRIVADA', 50000, 'FIC'),
    (now(), 'FDO-ACCIONES', 'FDO-ACCIONES', 250000, 'FIC'),
    (now(), 'FPV_BTG_PACTUAL_DINAMICA', 'FPV_BTG_PACTUAL_DINAMICA', 100000, 'FPV');
