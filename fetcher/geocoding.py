import requests
from time import sleep

API_URL = "https://nominatim.openstreetmap.org/search"

headers = {
    # Used to identify the application and a contact email
    # This is required by the Nominatim API
    "User-Agent": "waterwize/1.0 (jharde03@uoguelph.ca)"
}


class Location:
    def __init__(self, address: str, lat: float, lon: float):
        self.address = address
        self.lat = lat
        self.lon = lon
    
    def __repr__(self):
        return f"Location({self.address}, {self.lat}, {self.lon})"



def geocode(address: str) -> Location | None:
    result = requests.get(API_URL, params={'q': address.lower(), 'format': 'jsonv2'}, headers=headers)
    
    if result is None or not result.ok:
        print(f"Cannot geocode '{address}'")
        return None
    
    try:
        # it returns a list of all possible locations matching that address, we just take the first one
        data = result.json()[0]
    except IndexError:
        # if an IndexError is raised, it means the response json is empty
        print(f"We have asked for the address '{address}' too recently or are being rate limited")
        return None
    
    return Location(address, data['lat'], data['lon'])





if __name__ == "__main__":
    test_addresses = [
        'Toronto', # This is vaugue so it will return multiple results
        '50 Stone Rd E, Guelph, ON, N1G 2W1',
    ]
    
    for address in test_addresses:
        location = geocode(address)
        print(f"{address}: {location}")
        sleep(1)