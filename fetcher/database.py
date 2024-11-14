import mysql.connector
from contextlib import contextmanager
from os import getenv
from time import sleep

# Extract connection parameters from environment variables
db_url = getenv('DB_ADDRESS')

# Parse the URL (or use os.environ if set as env variables)
config = {
    'user': getenv('DB_USER'),
    'password': getenv('DB_PASSWORD'),
    'host': getenv('DB_HOST'),  # matches the service name in docker-compose.yml
    'database': getenv('DB_DATABASE'),
    'port': 3306,
    'charset': 'utf8mb4',
    'collation': 'utf8mb4_unicode_ci', # the default collation, utf8mb4_0900_ai_ci is not supported by the db
}

# resusable context manager for the database connection and cursor
@contextmanager
def get_db(auto_commit=True):
    connection = None
    cursor = None
    tries_remaining = 3
    while tries_remaining > 0 and not connection:
        try:
            connection = mysql.connector.connect(**config, autocommit=auto_commit)
        except mysql.connector.Error as e:
            tries_remaining -= 1
            print(f"Failed to connect to the database. {tries_remaining} tries remaining... \n{e}")
            sleep(5)
    
    if not connection:
        print("Failed to connect to the database.")
        return
    
    try:
        cursor = connection.cursor(
            dictionary=True, # cursor returns rows as dictionaries
            prepared=True # allows you to use '?' placeholders in queries
        )
        yield cursor
        
    except mysql.connector.Error as e:
        print(f"Error with database connection: {e}")
        if connection:
            connection.rollback()
        
    finally:
        if cursor:
            cursor.close()
        if connection:
            connection.commit()
            connection.close()
