from datetime import datetime, timedelta
from database import get_db


def fetch_data_by_time_period(table, time_period_days):
    check_date = datetime.now() - timedelta(days=time_period_days)
    print('CHECK HERE', check_date)

    formatted_date = check_date.strftime("%Y-%m-%d %H:%M:%S")
    print('CHECK HERE', formatted_date)  # Output in desired format

    # using last_updated since this is common among all, might have to change based on what we need
    query = f"""
        SELECT * FROM {table} 
        WHERE last_updated >= '{formatted_date}'
    """

    # error here: unable to connect to the db
    with get_db() as cursor:
        cursor.execute(query)
        return cursor.fetchall()


def fetch_processed_data(time_period_days=30):
    # fetch data from the database within the last `time_period_days` days
    print(
        f"Fetching Air Emissions data from the last {time_period_days} days...")
    air_emissions_data = fetch_data_by_time_period(
        'Air_Emissions_By_Site', time_period_days)
    if air_emissions_data:
        print(f"Found {len(air_emissions_data)} records in Air Emissions.")
    else:
        print("An error occured")

    print(f"Fetching Wastewater data from the last {time_period_days} days...")
    wastewater_data = fetch_data_by_time_period(
        'Industrial_Wastewater_By_Facility', time_period_days)
    print(f"Found {len(wastewater_data)} records in Wastewater.")

    print(
        f"Fetching Water Quality data from the last {time_period_days} days...")
    water_quality_data = fetch_data_by_time_period(
        'Stream_Water_Quality', time_period_days)
    print(f"Found {len(water_quality_data)} records in Water Quality.")


if __name__ == "__main__":
    air_emissions_data = fetch_data_by_time_period(
        'Air_Emissions_By_Site', 30)
