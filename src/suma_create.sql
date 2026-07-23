create table users(
    id integer primary key autoincrement,
    uid TEXT not null unique,
    username TEXT not null unique,
    password TEXT not null
);