CREATE TABLE users(
                      id INTEGER PRIMARY KEY AUTOINCREMENT,
                      uid TEXT NOT NULL UNIQUE,
                      username TEXT NOT NULL UNIQUE CHECK(length(username) <= 50),
                      password TEXT NOT NULL CHECK(length(password) <= 255)
);