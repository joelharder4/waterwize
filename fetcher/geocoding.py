import requests
import re # regex
from time import sleep

# API_URL = "https://nominatim.openstreetmap.org/search"

# headers = {
#     # Used to identify the application and a contact email
#     # This is required by the Nominatim API
#     "User-Agent": "waterwize/1.0 (jharde03@uoguelph.ca)"
# }

url = "https://forward-reverse-geocoding.p.rapidapi.com/v1/search"

# querystring = {"q":"New York City NY USA","format":"json","addressdetails":"1","namedetails":"0","accept-language":"en","limit":"5","bounded":"0","polygon_text":"0","polygon_svg":"0","polygon_kml":"0","polygon_geojson":"0","polygon_threshold":"0.0"}

headers = {
	"x-rapidapi-key": "9853679d98msh32fd8e2874454e8p1de34fjsna011a589f483",
	"x-rapidapi-host": "forward-reverse-geocoding.p.rapidapi.com"
}


class Location:
    def __init__(self, address: str, lat: float, lon: float):
        self.address = address
        self.lat = lat
        self.lon = lon
    
    def __repr__(self):
        return f"Location({self.address}, {self.lat}, {self.lon})"



def geocode(address: str) -> Location | None:
    result = requests.get(url, params={'q': address.lower(), 'format': 'json', 'accept-language': 'en', 'limit': '1'}, headers=headers)
    
    if result is None or not result.ok:
        return None
    
    try:
        # it returns a list of all possible locations matching that address, we just take the first one
        data = result.json()[0]
    except (IndexError, KeyError):
        # if an IndexError is raised, it means the response json is empty
        # print(f"Could not geocode '{address}' or being rate limited")
        return None
    
    return Location(address, data['lat'], data['lon'])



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

    # Remove community names like 'Nanticoke' (hardcoded)
    community_names = [
        'Nanticoke',
        'Tiverton',
    ]
    for name in community_names:
        if name in address:
            address = address.replace(name, "")
    
    return address


if __name__ == "__main__":
    test_addresses = [
        '177 Tie Rd Tiverton', # 177 Tie Rd, ON
        '2330 Haldimand Road 3 Nanticoke', # 2330 Haldimand Road 3, ON
        '1701 Elm Street Unit 1', # 1701 Elm Street, ON
        '1701 Elm Street Unit 2', # 1701 Elm Street, ON
        '3 and 4 - 95 Deerhurst Dr', # 95 Deerhurst Dr, ON
    ]
    
    for address in test_addresses:
        formatted = format_address(address)
        location = geocode(formatted)
        if location:
            print(f"{location.address} -> ({location.lat}, {location.lon})")
        else:
            print(f"Failed to geocode '{address}'")
        sleep(0.3) # We can only make 3 requests per second to the API