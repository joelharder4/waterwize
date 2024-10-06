from fastapi import FastAPI, HTTPException
import requests
import json
from pydantic import BaseModel
from database import get_db

app = FastAPI()


class Note(BaseModel):
    id: int
    text: str
    status: str
    dueDate: str


API_URL = 'http://backend:8080/api/notes/add'


def get_data():
    try:
        response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/todolist",
                                headers={"Apikey": "pnz6reppF5ZHxlPJbFUboYzc-wqqD8hiekv84tmM9NWgSZ_gl9uXag"})
        response.raise_for_status()
        if 'detail' in response.json() and response.json()['detail'] == 'Given table cannot be found.':
            print("Given table cannot be found.")
            return []
        return response.json()
    except requests.exceptions.HTTPError as http_error:
        print(f"HTTP error: {http_error}")
        return []


def parse_data(notes):
    parse_status(notes)
    parsed_data = []
    for note in notes:
        new_note = Note(
            id=note['id'],
            text=note['Description'],
            dueDate=note['Due_Date'],
            status=note['Status']
        )
        parsed_data.append(new_note)
        print(new_note)
    return parsed_data


def parse_status(notes):
    for note in notes:
        if (note['Status'] == 'Doing'):
            note['Status'] = 'In Progress'


def save_data(parsed_data):
    try:
        for note in parsed_data:
            response = requests.post(API_URL, json=note.dict())
            if response.status_code == 200:
                print("Note added successfully to the database")
            else:
                print(
                    f"Error adding note: HTTP {response.status_code} - {response.text}")
    except Exception as error:
        print("An error occurred while adding notes to the database:", error)


@app.post("/fetcher")
def fetcher():
    data_returned = get_data()
    if not (data_returned):
        print("No data returned from the API.")
    else:
        parsed_data = parse_data(data_returned)
        save_data(parsed_data)
        return {"Successfully added!"}
    return {"Error adding"}

@app.get("/dbexample")
def dbtest():
    # get_db() will yield a cursor object that can be used to interact with the database
    with get_db() as db:
        db.execute(f"INSERT INTO note (text, due_date) VALUES (?, ?)", ("test note", "2025-06-19"))
        db.execute("SELECT * FROM note")
        return db.fetchall()

# if __name__ == "__main__":
#    fetcher()
