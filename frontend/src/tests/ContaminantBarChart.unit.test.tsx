// import React from "react";
// import { render, screen, waitFor } from "@testing-library/react";
// import ContaminantBarChart from "../components/ContaminantBarChart";
// import { getAllContaminants } from '../services/ContaminantService';

// jest.mock('../services/ContaminantService');

// const mockContaminants = [
// 	{
// 		contaminant: 'Contaminant 1',
// 		averageMinimum: 10,
// 		averageMaximum: 50,
// 		contaminantLimit: 40,
// 		unit: 'µg/m≥',
// 	},
// 	{
// 		contaminant: 'Contaminant 2',
// 		averageMinimum: 20,
// 		averageMaximum: 60,
// 		contaminantLimit: 55,
// 		unit: 'µg/m≥',
// 	},
// 	{
// 		contaminant: 'Contaminant 3',
// 		averageMinimum: 5,
// 		averageMaximum: 35,
// 		contaminantLimit: 30,
// 		unit: 'µg/m≥',
// 	},
// ];

// describe('Contaminant Bar Graph Chart Testing', () => {
// 	beforeEach(() => {
// 		(getAllContaminants as jest.Mock).mockResolvedValue(mockContaminants);
// 	});

// 	afterEach(() => {
// 		jest.clearAllMocks();
// 	});

// 	test('testing if loading state is display initially', () => {
// 		(getAllContaminants as jest.Mock).mockResolvedValueOnce(new Promise(() => { }));

// 		render(<ContaminantBarChart />);

// 		//check if the "Loading..."  is displayed
// 		expect(screen.getByText(/Loading.../i)).toBeInTheDocument();
// 	});

// 	test('testing if the chart is displayed after data is fetched', async () => {
// 		render(<ContaminantBarChart />);

// 		await waitFor(() => expect(screen.queryByText(/Loading.../i)).not.toBeInTheDocument());

// 		expect(screen.getByText(/Average Contaminant Levels vs Regulatory Limit/i)).toBeInTheDocument();

// 		expect(screen.getByText(/Contaminant 1/i)).toBeInTheDocument();
// 		expect(screen.getByText(/Contaminant 2/i)).toBeInTheDocument();
// 		expect(screen.getByText(/Contaminant 3/i)).toBeInTheDocument();
// 	});
// });