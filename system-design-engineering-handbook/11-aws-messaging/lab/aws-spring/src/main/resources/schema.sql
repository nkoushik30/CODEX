create table if not exists orders (
  order_id varchar(36) primary key,
  idempotency_key varchar(128) not null unique,
  item_id varchar(128) not null,
  quantity integer not null check (quantity between 1 and 100),
  status varchar(32) not null
);
create table if not exists outbox (
  event_id varchar(36) primary key,
  event_type varchar(80) not null,
  payload jsonb not null,
  created_at timestamptz not null default now(),
  published_at timestamptz
);
create table if not exists processed_events (
  event_id varchar(36) primary key,
  processed_at timestamptz not null default now()
);
