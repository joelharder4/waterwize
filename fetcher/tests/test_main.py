import unittest
from unittest.mock import patch, MagicMock
import main 
import json

class TestDataInsertion(unittest.TestCase):

    @patch("main.get_db")
    def test_insert_air_emissions_data(self, mock_get_db):

        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor
        sample_data = [{'id': 1, 'site_id': 1, 'Type of Exceedance': 'Test', 'Exceedance Start Date': '2020-10-10', 'Exceedance End Date': '2021-04-10', 'Contaminant': 'Co2', 'Contaminant Limit': 'Test', 'Contaminant Unit': 'Test', 'Limit Frequency': 'Test', 'No of Exceedances': 10, 'Quantity Minimum*': 1.2, 'Quantity Maximum*': 6.4, 'Facility Action': None, 'Ministry Action': None, 'Air Dispersion Modeling': None, 'Site Address': '123 Test St', 'last_updated': '2024-11-01', '\ufeffFacility Owner': 'Test Owner', 'Site Municipality': 'Test City', 'District': 'Test District', 'Sector': 'Industrial'}]
        main.insert_air_emissions_data(sample_data)
        self.assertTrue(mock_cursor.execute.called)
        self.assertEqual(mock_cursor.execute.call_count, 3)

    @patch("main.http.client.HTTPSConnection")
    def test_get_data(self, mock_https_connection):
        mock_connection = MagicMock()
        mock_https_connection.return_value = mock_connection
        mock_response = MagicMock()
        mock_response.status = 200
        mock_response.read.return_value = json.dumps([{"id": 1}]).encode('utf-8')
        mock_connection.getresponse.return_value = mock_response

        endpoint = "/data/test_endpoint"
        data = main.get_data(endpoint)


        self.assertEqual(data, [{"id": 1}])
        mock_connection.request.assert_called_with("GET", endpoint, headers={'Apikey': main.api_key})

    @patch("main.get_db")
    def test_insert_wastewater_data(self, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor

        sample_data = [{
            'id': 1,
            'last_updated': '2024-11-01',
            'Works Name': 'Test Works',
            'Company Code': 'TC',
            'Municipality': 'Test City',
            'SAMPLEDATE': '2023-10-10',
            'Control Point Name': 'CP1',
            'Control Point ID': 101,
            'Parameter Name': 'pH',
            'Parameter Reported As': 'Test',
            'Frequency': 'Monthly',
            'Result Structure': 'Single',
            'Component Type': 'Type1',
            'Value': 7.5,
            'Unit of Measure': 'pH units',
            'Regulation': 'Reg1'
        }]
        main.insert_wastewater_data(sample_data)
        self.assertTrue(mock_cursor.execute.called)
        self.assertEqual(mock_cursor.execute.call_count, 1)


    @patch("main.get_db")
    def test_insert_water_quality_samples(self, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor

        sample_data = [{
            'id': 1,
            'last_updated': '2024-11-01',
            '\ufeffSTATION': 'Station1',
            'PARM': 'Parameter1',
            'PARM_DESCRIPTION': 'Description1',
            'DATE_YYYYMMDD': '2023-10-10',
            'TIME_HH:MM': '12:00',
            'FIELD_NO': 'Field1',
            'REMARK_CODE': 'Remark1',
            'RESULT': 'Result1',
            'VALUQUALIFI': 'Qualifier1',
            'UNITS': 'Units1',
            'ANALMETHOD': 'Method1'
        }]

        main.insert_water_quality_samples(sample_data)
        self.assertTrue(mock_cursor.execute.called)
        self.assertEqual(mock_cursor.execute.call_count, 1)

    @patch("main.get_db")
    def test_insert_stream_monitoring_data(self, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor

        sample_data = [{
            'id': 1,
            'last_updated': '2024-11-01',
            'STATION': 'Station1',
            'NAME': 'River1',
            'LATITUDE': 43.5448,
            'LONGITUDE': -80.2482,
            'LOCATION': 'Test Location',
            'FIRST_YR': 2000,
            'LAST_YR': 2023
        }]

        main.insert_stream_monitoring_data(sample_data)
        self.assertTrue(mock_cursor.execute.called)
        self.assertEqual(mock_cursor.execute.call_count, 1)

    @patch("main.get_db")
    def test_calculate_contaminant_averages(self, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor

        main.calculate_contaminant_averages()

        mock_cursor.execute.assert_called_once_with("CALL calculate_contaminant_averages();")

    @patch("main.http.client.HTTPSConnection")
    def test_get_data(self, mock_https_connection):
        mock_connection = MagicMock()
        mock_https_connection.return_value = mock_connection
        mock_response = MagicMock()
        mock_response.status = 200
        mock_response.read.return_value = json.dumps([{"id": 1}]).encode('utf-8')
        mock_connection.getresponse.return_value = mock_response

        endpoint = "/data/test_endpoint"
        data = main.get_data(endpoint)

        self.assertEqual(data, [{"id": 1}])
        mock_connection.request.assert_called_with("GET", endpoint, headers={'Apikey': main.api_key})

    @patch("main.http.client.HTTPSConnection")
    def test_get_data_error_handling(self, mock_https_connection):
        # Simulate an HTTP error response
        mock_connection = MagicMock()
        mock_https_connection.return_value = mock_connection
        mock_response = MagicMock()
        mock_response.status = 404
        mock_response.reason = 'Not Found'
        mock_response.read.return_value = b''
        mock_connection.getresponse.return_value = mock_response

        endpoint = "/data/invalid_endpoint"
        data = main.get_data(endpoint)

        self.assertEqual(data, [])
        mock_connection.request.assert_called_with("GET", endpoint, headers={'Apikey': main.api_key})

    @patch("main.http.client.HTTPSConnection")
    def test_get_data_exception_handling(self, mock_https_connection):
        # Simulate an exception during the HTTP request
        mock_https_connection.side_effect = Exception("Network error")

        endpoint = "/data/test_endpoint"
        data = main.get_data(endpoint)

        self.assertEqual(data, [])

    @patch("main.get_db")
    @patch("main.gcode.geocode")
    def test_insert_air_emissions_data_geocoding(self, mock_geocode, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor
        # Simulate geocoding failure
        mock_cursor.fetchone.return_value = None
        mock_geocode.return_value = None

        sample_data = [{
            'id': 1,
            'site_id': 1,
            'Type of Exceedance': 'Test',
            'Exceedance Start Date': '2020-10-10',
            'Exceedance End Date': '2021-04-10',
            'Contaminant': 'Co2',
            'Contaminant Limit': 'Test',
            'Contaminant Unit': 'Test',
            'Limit Frequency': 'Test',
            'No of Exceedances': 10,
            'Quantity Minimum*': 1.2,
            'Quantity Maximum*': 6.4,
            'Facility Action': None,
            'Ministry Action': None,
            'Air Dispersion Modeling': None,
            'Site Address': 'Unknown Address',
            'last_updated': '2024-11-01',
            '\ufeffFacility Owner': 'Test Owner',
            'Site Municipality': 'Test City',
            'District': 'Test District',
            'Sector': 'Industrial'
        }]

        main.insert_air_emissions_data(sample_data)

        # Check that geocode was called
        mock_geocode.assert_called_once_with('Unknown Address')
        # Ensure that the execute method was still called for inserting data
        self.assertTrue(mock_cursor.execute.called)
        self.assertGreaterEqual(mock_cursor.execute.call_count, 1)

    @patch("main.get_db")
    def test_insert_functions_with_empty_data(self, mock_get_db):
        mock_cursor = MagicMock()
        mock_get_db.return_value.__enter__.return_value = mock_cursor

        # Test with empty data lists
        main.insert_air_emissions_data([])
        main.insert_wastewater_data([])
        main.insert_stream_monitoring_data([])
        main.insert_water_quality_samples([])

        # Ensure that execute was not called since there's no data
        self.assertFalse(mock_cursor.execute.called)

    @patch("main.get_data")
    @patch("main.insert_air_emissions_data")
    @patch("main.insert_stream_monitoring_data")
    @patch("main.insert_water_quality_samples")
    @patch("main.insert_wastewater_data")
    def test_insert_data(self, mock_insert_wastewater, mock_insert_water_quality,
                         mock_insert_stream_monitoring, mock_insert_air_emissions, mock_get_data):
        # Prepare mock data
        mock_get_data.return_value = [{"id": 1}]
        # Test each endpoint
        endpoints = [
            "/data/Air_Emissions_By_Site",
            "/data/Stream_Water_Quality_Monitoring",
            "/data/Stream_Water_Quality",
            "/data/Industrial_Wastewater_By_Facility",
        ]
        for endpoint in endpoints:
            main.insert_data(mock_get_data.return_value, endpoint)

        # Assert that the correct insert functions were called
        mock_insert_air_emissions.assert_called_once_with(mock_get_data.return_value)
        mock_insert_stream_monitoring.assert_called_once_with(mock_get_data.return_value)
        mock_insert_water_quality.assert_called_once_with(mock_get_data.return_value)
        mock_insert_wastewater.assert_called_once_with(mock_get_data.return_value)


if __name__ == "__main__":
    unittest.main()
