import React from "react";
import { render, screen, waitFor } from "@testing-library/react";
import ContaminantBarChart from "./ContaminantBarChart";

describe("Contaminant Bar Graph Chart Tests", () => {
	test("testing if a loading state is displayed initially", () => {
		render(<ContaminantBarChart />);

		expect(screen.getByText("Loading...")).toBeInTheDocument();
	});


});  