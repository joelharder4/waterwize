import mariadb
import sys
import os

try:
    # environment variables are created in the docker-compose file
    conn = mariadb.connect(
        user=os.getenv('DB_USER'),
        password=os.getenv('DB_PASSWORD'),
        host=os.getenv('DB_ADDRESS'),
        port=3306,
        database=os.getenv('DB_DATABASE')
    )
except mariadb.Error as e:
    print(f"Error connecting to MariaDB Platform: {e}")
    sys.exit(1)


def get_db():
    cur = conn.cursor()
    try:
        yield cur
    finally:
        cur.close()