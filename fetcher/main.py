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
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """

    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['\ufeffFacility Owner'], row['Site Address'],
                row['Site Municipality'], row['Sector'], row['District'], row['Contaminant'],
                row['Type of Exceedance'], row['Exceedance Start Date'], row['Exceedance End Date'],
                row['Contaminant Limit'], row['Contaminant Unit'], row['Limit Frequency'],
                row['No of Exceedances'], row['Quantity Minimum*'], row['Quantity Maximum*'],
                row['Facility Action'], row['Ministry Action'], row['Air Dispersion Modeling']
            ))
            
def insert_wastewater_data(data):
    query = """
        INSERT INTO Industrial_Wastewater_By_Facility (
            id, last_updated, sector, works_name, company_code, municipality, sample_date, control_point_name,
            control_point_id, parameter_name, parameter_reported_as, frequency, result_structure,
            component_type, value, unit_of_measure, regulation
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """
    
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['\ufeffSECTOR'], row['Works Name'], row['Company Code'],
                row['Municipality'], row['SAMPLEDATE'], row['Control Point Name'], row['Control Point ID'],
                row['Parameter Name'], row['Parameter Reported As'], row['Frequency'], row['Result Structure'],
                row['Component Type'], row['Value'], row['Unit of Measure'], row['Regulation']
            ))

def insert_water_quality_data(data):
    query = """
        INSERT INTO Stream_Water_Quality (
            id, last_updated, station, parm, parm_description, year, date_yyyymmdd, time_hh_mm,
            field_no, remark_code, result, valuqualifi, units, analmethod
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """
    
    with get_db() as cursor:
        for row in data:
            cursor.execute(query, (
                row['id'], row['last_updated'], row['\ufeffSTATION'], row['PARM'], row['PARM_DESCRIPTION'],
                row['YEAR'], row['DATE_YYYYMMDD'], row['TIME_HH:MM'], row['FIELD_NO'], row['REMARK_CODE'],
                row['RESULT'], row['VALUQUALIFI'], row['UNITS'], row['ANALMETHOD']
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
    "/data/Stream_Water_Quality",
    "/data/Industrial_Wastewater_By_Facility"
    ]
    air_data = get_data(endpoints[0])
    if air_data:
        insert_air_emissions_data(air_data)
        print("air data added")
    else:
        print("No data could be fetched.")
    water_data = get_data(endpoints[1])
    if water_data:
        insert_water_quality_data(water_data)
        print("water data added")
    else:
        print("No data could be fetched.")
    waste_data = get_data(endpoints[2])
    if waste_data:
        insert_wastewater_data(waste_data)
        print("waste data added")
    else:
        print("No data could be fetched.")