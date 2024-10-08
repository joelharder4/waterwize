import http.client
import json
from database import get_db

host = "cis-data-service.socs.uoguelph.ca"
api_key = "pnz6reppF5ZHxlPJbFUboYzc-wqqD8hiekv84tmM9NWgSZ_gl9uXag"

def insert_air_emissions_data(data):
    query = """
        INSERT INTO Air_Emissions_By_Site (
            id, last_updated, facility_owner, site_address, site_municipality, sector, district,
            contaminant, type_of_exceedance, exceedance_start_date, exceedance_end_date, contaminant_limit,
            contaminant_unit, limit_frequency, no_of_exceedances, quantity_minimum, quantity_maximum,
            facility_action, ministry_action, air_dispersion_modeling
        ) VALUES (?, ?, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
    """
    
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['facility_owner'], row['site_address'],
                row['site_municipality'], row['sector'], row['district'], row['contaminant'],
                row['type_of_exceedance'], row['exceedance_start_date'], row['exceedance_end_date'],
                row['contaminant_limit'], row['contaminant_unit'], row['limit_frequency'],
                row['no_of_exceedances'], row['quantity_minimum'], row['quantity_maximum'],
                row['facility_action'], row['ministry_action'], row['air_dispersion_modeling']
            ))
        return d

def insert_wastewater_data(data):
    query = """
        INSERT INTO Industrial_Wastewater_By_Facility (
            id, last_updated, sector, works_name, company_code, municipality, sample_date, control_point_name,
            control_point_id, parameter_name, parameter_reported_as, frequency, result_structure,
            component_type, value, unit_of_measure, regulation
        ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
    """
    
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['sector'], row['works_name'], row['company_code'],
                row['municipality'], row['sample_date'], row['control_point_name'], row['control_point_id'],
                row['parameter_name'], row['parameter_reported_as'], row['frequency'], row['result_structure'],
                row['component_type'], row['value'], row['unit_of_measure'], row['regulation']
            ))

def insert_water_quality_data(data):
    query = """
        INSERT INTO Stream_Water_Quality (
            id, last_updated, station, parm, parm_description, year, date_yyyymmdd, time_hh_mm,
            field_no, remark_code, result, valuqualifi, units, analmethod
        ) VALUES (%s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
    """
    
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['station'], row['parm'], row['parm_description'],
                row['year'], row['date_yyyymmdd'], row['time_hh_mm'], row['field_no'], row['remark_code'],
                row['result'], row['valuqualifi'], row['units'], row['analmethod']
            ))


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
    "/data/Water_Quality_By_Site",
    "/data/Industrial_Wastewater_Discharge"
    ]
    air_data = get_data(endpoints[0])
    if air_data:
        #insert_air_emissions_data(air_data)
        print("air data added")
    else:
        print("No data could be fetched.")
    water_data = get_data(endpoints[1])
    if water_data:
        #insert_air_emissions_data(water_data)
        print("water data added")
    else:
        print("No data could be fetched.")
    waste_data = get_data(endpoints[2])
    if waste_data:
        #insert_air_emissions_data(waste_data)
        print("waste data added")
    else:
        print("No data could be fetched.")