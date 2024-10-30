import http.client
import json
from database import get_db

host = "cis-data-service.socs.uoguelph.ca"
api_key = "pnz6reppF5ZHxlPJbFUboYzc-wqqD8hiekv84tmM9NWgSZ_gl9uXag"

def insert_air_emissions_data(data):
    query_sites = """
        INSERT INTO site (
            id, last_updated, owner, address, municipality,
            district, sector
        ) VALUES (?, ?, ?, ?, ?, ?, ?)
    """

    query_exceedances = """
        INSERT INTO exceedance (
            id, site_id, exceedance_type, start_date, end_date, contaminant,
            contaminant_limit, contaminant_unit, limit_frequency, number_of_exceedances,
            quantity_minimum, quantity_maximum, internal_action, external_action,
            air_dispersion_modeling
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """

    print("There are ", len(data), " row of the air emissions data.")
    site_id = 1;
    with get_db() as cursor:
        for row in data:
            cursor.execute(query_sites, (
                site_id, row['last_updated'], row['\ufeffFacility Owner'], row['Site Address'],
                row['Site Municipality'], row['District'], row['Sector']
            ))

            cursor.execute(query_exceedances, (
                row['id'], site_id, row['Type of Exceedance'],
                row['Exceedance Start Date'], row['Exceedance End Date'], row['Contaminant'],
                row['Contaminant Limit'], row['Contaminant Unit'].strip(), row['Limit Frequency'],
                row['No of Exceedances'], row['Quantity Minimum*'], row['Quantity Maximum*'],
                row['Facility Action'], row['Ministry Action'], row['Air Dispersion Modeling']
            ))

            site_id = site_id + 1;

def insert_wastewater_data(data):
    query = """
        INSERT INTO industrial_wastewater (
            id, last_updated, facility, company_code, municipality, sample_date, control_point, control_point_id,
            parameter_name, parameter_reported_as, frequency, result_structure, component_type, value,
            unit_of_measure, regulation
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """

    print("There are ", len(data), " row of the industrial wastewater data.")
    print("Inserting 2500 of them.")
    with get_db() as cursor:
        # for row in data:
        for i in range (2500):
            row = data[i];
            cursor.execute(query, (
                row['id'], row['last_updated'], row['Works Name'], row['Company Code'], row['Municipality'],
                row['SAMPLEDATE'], row['Control Point Name'], row['Control Point ID'], row['Parameter Name'],
                row['Parameter Reported As'], row['Frequency'], row['Result Structure'],
                row['Component Type'], row['Value'], row['Unit of Measure'],
                row['Regulation']
            ))

def insert_stream_monitoring_data(data):
    query = """
        INSERT INTO stream (
            id, last_updated, station, name, latitude, longitude, location_description,
            first_record, last_record
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
    """
    print("Inserting ", len(data), " rows into the stream table.")
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                    row['id'], row['last_updated'], row['STATION'], row['NAME'],
                    row['LATITUDE'], row['LONGITUDE'], row['LOCATION'],
                    row['FIRST_YR'], row['LAST_YR']
                ))

def insert_water_quality_samples(data):
    query = """
        INSERT INTO water_quality_sample (
            id, last_updated, station, parameter, parameter_description, date, time,
            field_number, remark_code, result, qualifier, unit, analytical_method
        ) VALUES (?, ?, ?, ?, ?, DATE(?), TIME(?), ?, ?, ?, ?, ?, ?)
    """
    print("There are ", len(data), " row of the water quality sample data.")
    print("Inserting 2500 of them.")
    with get_db() as cursor:
        # for row in data:
        for i in range (2500):
            row = data[i];
            cursor.execute(query, (
                row['id'], row['last_updated'], row['\ufeffSTATION'], row['PARM'], row['PARM_DESCRIPTION'],
                row['DATE_YYYYMMDD'], row['TIME_HH:MM'], row['FIELD_NO'], row['REMARK_CODE'],
                row['RESULT'], row['VALUQUALIFI'], row['UNITS'], row['ANALMETHOD']
            ))

def calculate_contaminant_averages():
    with get_db() as cursor:
        # cursor.callproc('calculate_contaminant_averages')
        cursor.execute("CALL calculate_contaminant_averages();");

def insert_data(data, endpoint):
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

    for endpoint in endpoints:
        data = get_data(endpoint)
        if data:
            insert_data(data, endpoint)
        else:
            print("Error fetching data from: ", endpoint)

    calculate_contaminant_averages()
