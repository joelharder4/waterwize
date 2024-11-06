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

        # Assert if insert statements were called on cursor
        self.assertTrue(mock_cursor.execute.called)
        self.assertEqual(mock_cursor.execute.call_count, 3)  # Replace 3 with the actual number of insertions expected

    @patch("main.http.client.HTTPSConnection")
    def test_get_data(self, mock_https_connection):
        # Mock the API response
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

    def test_insert_wastewater_data(self):

        pass

    def test_calculate_contaminant_averages(self):

        pass

if __name__ == "__main__":
    unittest.main()
