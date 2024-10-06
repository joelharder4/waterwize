import http.client
import json

host = "cis-data-service.socs.uoguelph.ca"
endpoint = "/data/Air_Emissions_By_Site"
api_key = "pnz6reppF5ZHxlPJbFUboYzc-wqqD8hiekv84tmM9NWgSZ_gl9uXag"

def get_data():
    try:
        connection = http.client.HTTPSConnection(host)

        headers = {
            'Apikey': api_key
        }
        connection.request("GET", endpoint, headers=headers)
        response = connection.getresponse()
        data = response.read()
        connection.close()

        if response.status == 200:
            return json.loads(data.decode('utf-8'))
        else:
            print(f"Error: HTTP {response.status} - {response.reason}")
            return []
    
    except Exception as error:
        print(f"An error occurred: {error}")
        return []

if __name__ == "__main__":
    data = get_data()
    if data:
        print(data)
    else:
        print("No data could be fetched.")
