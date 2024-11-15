import http.client
import json
from database import get_db
import geocoding as gcode
from time import sleep

host = "cis-data-service.socs.uoguelph.ca"
api_key = "pnz6reppF5ZHxlPJbFUboYzc-wqqD8hiekv84tmM9NWgSZ_gl9uXag"

def insert_air_emissions_data(data):
    insert_sites = """
        INSERT INTO site (
            id, last_updated, owner, address, municipality,
            district, sector
        ) VALUES (%s, %s, %s, %s, %s, %s, %s)
        ON DUPLICATE KEY UPDATE
            owner =        IF(VALUES(last_updated) > last_updated, VALUES(owner), owner),
            address =      IF(VALUES(last_updated) > last_updated, VALUES(address), address),
            municipality = IF(VALUES(last_updated) > last_updated, VALUES(municipality), municipality),
            district =     IF(VALUES(last_updated) > last_updated, VALUES(district), district),
            sector =       IF(VALUES(last_updated) > last_updated, VALUES(sector), sector),
            last_updated = IF(VALUES(last_updated) > last_updated, VALUES(last_updated), last_updated);
    """

    insert_exceedances = """
        INSERT INTO exceedance (
            id, site_id, exceedance_type, start_date, end_date, contaminant,
            contaminant_limit, contaminant_unit, limit_frequency, number_of_exceedances,
            quantity_minimum, quantity_maximum, internal_action, external_action,
            air_dispersion_modeling, last_updated
        ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
        ON DUPLICATE KEY UPDATE
            site_id =                 IF(VALUES(last_updated) > last_updated, VALUES(site_id), site_id),
            exceedance_type =         IF(VALUES(last_updated) > last_updated, VALUES(exceedance_type), exceedance_type),
            start_date =              IF(VALUES(last_updated) > last_updated, VALUES(start_date), start_date),
            end_date =                IF(VALUES(last_updated) > last_updated, VALUES(end_date), end_date),
            contaminant =             IF(VALUES(last_updated) > last_updated, VALUES(contaminant), contaminant),
            contaminant_limit =       IF(VALUES(last_updated) > last_updated, VALUES(contaminant_limit), contaminant_limit),
            contaminant_unit =        IF(VALUES(last_updated) > last_updated, VALUES(contaminant_unit), contaminant_unit),
            limit_frequency =         IF(VALUES(last_updated) > last_updated, VALUES(limit_frequency), limit_frequency),
            number_of_exceedances =   IF(VALUES(last_updated) > last_updated, VALUES(number_of_exceedances), number_of_exceedances),
            quantity_minimum =        IF(VALUES(last_updated) > last_updated, VALUES(quantity_minimum), quantity_minimum),
            quantity_maximum =        IF(VALUES(last_updated) > last_updated, VALUES(quantity_maximum), quantity_maximum),
            internal_action =         IF(VALUES(last_updated) > last_updated, VALUES(internal_action), internal_action),
            external_action =         IF(VALUES(last_updated) > last_updated, VALUES(external_action), external_action),
            air_dispersion_modeling = IF(VALUES(last_updated) > last_updated, VALUES(air_dispersion_modeling), air_dispersion_modeling),
            last_updated =            IF(VALUES(last_updated) > last_updated, VALUES(last_updated), last_updated);
    """

    insert_locations = """
        INSERT INTO site_location 
            (address, latitude, longitude)
        VALUES (%s, %s, %s)
        ON DUPLICATE KEY UPDATE
            latitude = VALUES(latitude),
            longitude = VALUES(longitude);
    """

    query_locations = """
        SELECT 1
        FROM site_location
        WHERE address = %s;
    """

    # print("There are ", len(data), " row of the air emissions data.")
    site_id = 1
    failed_geocodes = set()

    with get_db() as cursor:
        for row in data:
            address = row['Site Address']
            cursor.execute(query_locations, (address,))
            location = cursor.fetchone()
            if not location and address not in failed_geocodes:
                new_location = gcode.geocode(address)

                if new_location:
                    cursor.execute(insert_locations, (address, new_location.lat, new_location.lon))
                    print(f"New location geocoded: {new_location}")
                else:
                    print(f"Failed to geocode '{address}'")
                    failed_geocodes.add(address)
                sleep(0.3) # We are limited to 3 requests per second

            site_data = []
            site_data.append((
                site_id,
                row['last_updated'],
                row['\ufeffFacility Owner'],
                address,
                row['Site Municipality'],
                row['District'],
                row['Sector']))

            exceedance_data = []
            exceedance_data.append((
                row['id'],
                site_id,
                row['Type of Exceedance'],
                row['Exceedance Start Date'],
                row['Exceedance End Date'],
                row['Contaminant'],
                row['Contaminant Limit'],
                row['Contaminant Unit'].strip(),
                row['Limit Frequency'],
                row['No of Exceedances'],
                row['Quantity Minimum*'],
                row['Quantity Maximum*'],
                row['Facility Action'],
                row['Ministry Action'],
                row['Air Dispersion Modeling'],
                row['last_updated']))

            site_id = site_id + 1;

            cursor.executemany(insert_sites, site_data)
            cursor.executemany(insert_exceedances, exceedance_data)


def insert_wastewater_data(data):

    query = """
        INSERT INTO industrial_wastewater (
            id, last_updated, facility, company_code, municipality, sample_date, control_point, control_point_id,
            parameter_name, parameter_reported_as, frequency, result_structure, component_type, value,
            unit_of_measure, regulation
        ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
    """

    list_data = [(
        row["id"],
        row["last_updated"],
        # row["SECTOR"], # this field isn't used.
        row["Works Name"],
        row["Company Code"],
        row["Municipality"],
        row["SAMPLEDATE"],
        row["Control Point Name"],
        row["Control Point ID"],
        row["Parameter Name"],
        row["Parameter Reported As"],
        row["Frequency"],
        row["Result Structure"],
        row["Component Type"],
        row["Value"],
        row["Unit of Measure"],
        row["Regulation"],
    ) for row in data]

    with get_db(False) as cursor:
        cursor.executemany(query, list_data)

def insert_stream_monitoring_data(data):
    query = """
        INSERT INTO stream (
            id, last_updated, station, name, latitude, longitude, location_description,
            first_record, last_record
            ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s)
    """

    list_data = [(
        row["id"],
        row["last_updated"],
        row["STATION"],
        row["NAME"],
        row["LATITUDE"],
        row["LONGITUDE"],
        row["LOCATION"],
        row["FIRST_YR"],
        row["LAST_YR"]
    ) for row in data]

    with get_db() as cursor:
        cursor.executemany(query, list_data)


def insert_water_quality_samples(data):
    query = """
        INSERT INTO water_quality_sample (
            id, last_updated, station, parameter, parameter_description, date, time,
            field_number, remark_code, result, qualifier, unit, analytical_method
        ) VALUES (%s, %s, %s, %s, %s, DATE(%s), TIME(%s), %s, %s, %s, %s, %s, %s)
    """

    list_data = [(
        row['id'],
        row['last_updated'],
        row['\ufeffSTATION'],
        row['PARM'],
        row['PARM_DESCRIPTION'],
        row['DATE_YYYYMMDD'],
        row['TIME_HH:MM'],
        row['FIELD_NO'],
        row['REMARK_CODE'],
        row['RESULT'],
        row['VALUQUALIFI'],
        row['UNITS'],
        row['ANALMETHOD']
    ) for row in data]

    with get_db(False) as cursor:
        cursor.executemany(query, list_data)
        # print(cursor._last_executed)

def calculate_contaminant_averages():
    with get_db() as cursor:
        # cursor.callproc('calculate_contaminant_averages')
        cursor.execute("CALL calculate_contaminant_averages();");

def calculate_stream_parameter_averages():
    with get_db() as cursor:
        cursor.execute("CALL calculate_stream_parameter_averages();");

def insert_data(data, endpoint):

    endpoints = [
        "/data/Air_Emissions_By_Site",
        "/data/Stream_Water_Quality_Monitoring",
        "/data/Stream_Water_Quality",
        "/data/Industrial_Wastewater_By_Facility",
    ]
    if endpoint == endpoints[0]: # Air Emissions By Site
        insert_air_emissions_data(data)
    elif endpoint == endpoints[1]: # Stream Water Quality Monitoring
        insert_stream_monitoring_data(data)
    elif endpoint == endpoints[2]: # Stream Water Quality
        insert_water_quality_samples(data)
    elif endpoint == endpoints[3]: # Industrial Waterwater By Facility
        insert_wastewater_data(data)
    else:
        print("ERROR!")

def get_data(endpoint):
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
    endpoints = [
        "/data/Air_Emissions_By_Site",
        "/data/Stream_Water_Quality_Monitoring",
        "/data/Stream_Water_Quality",
        "/data/Industrial_Wastewater_By_Facility",
    ]

    print("Running fetcher cron job...")

    for endpoint in endpoints:
        data = get_data(endpoint)
        if data:
            insert_data(data, endpoint)
        else:
            print("Error fetching data from: ", endpoint)

    calculate_contaminant_averages()

    calculate_stream_parameter_averages()

    print("Data insertion complete.")
