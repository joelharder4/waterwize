import requests
import re # regex
from dotenv import load_dotenv
from os import getenv
from time import sleep

load_dotenv()

url = "https://forward-reverse-geocoding.p.rapidapi.com/v1/search"

headers = {
	"x-rapidapi-key": getenv('GEOCODING_API_KEY'),
	"x-rapidapi-host": "forward-reverse-geocoding.p.rapidapi.com"
}


class Location:
    def __init__(self, address: str, lat: float, lon: float):
        self.address = address
        self.lat = lat
        self.lon = lon
    
    def __repr__(self):
        return f"Location({self.address} -> {self.lat}, {self.lon})"



def format_address(address: str) -> str:
    if not address:
        return ""
    
    # Add ", ON" to the end
    if not address.endswith(", ON"):
        address += ", ON"

    # Remove "Unit #"
    address = re.sub(r"Unit \d+", "", address)

    # Remove "# and # - " from the address
    address = re.sub(r"\d+ and \d+ - ", "", address)

    # Remove community names (hardcoded)
    community_names = [
        'Nanticoke',
        'Tiverton',
    ]
    for name in community_names:
        if name in address:
            address = address.replace(name, "")
    
    return address



def geocode(address: str) -> Location | None:
    address = format_address(address)
    result = requests.get(url, params={'q': address.lower(), 'format': 'json', 'accept-language': 'en', 'limit': '1'}, headers=headers)
    
    if result is None or not result.ok:
        return None
    
    try:
        # it returns a list of all possible locations matching that address, we just take the first one
        data = result.json()[0]
    except (IndexError, KeyError):
        # if an IndexError is raised, it means the response json is empty
        return None
    
    return Location(address, data['lat'], data['lon'])


# Testing purposes only
if __name__ == "__main__":
    test_addresses = [
        # '177 Tie Rd Tiverton', # 177 Tie Rd, ON
        # '2330 Haldimand Road 3 Nanticoke', # 2330 Haldimand Road 3, ON
        # '1701 Elm Street Unit 1', # 1701 Elm Street, ON
        # '1701 Elm Street Unit 2', # 1701 Elm Street, ON
        # '3 and 4 - 95 Deerhurst Dr', # 95 Deerhurst Dr, ON
        '5830 Dixie Rd N',
        '1801 Hopkins St S',
    ]
    
    for address in test_addresses:
        location = geocode(address)
        if location:
            print(location)
        else:
            print(f"Failed to geocode '{address}'")
        sleep(0.3) # We can only make 3 requests per second to the API
