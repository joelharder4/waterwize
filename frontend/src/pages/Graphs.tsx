import React from "react";
import ContaminantBarChart from "../components/ContaminantBarChart";

const Graphs: React.FC = () => {
	return (
		<div style={{ padding: "20px", color: "black" }}>
			<h1
				style={{
					textAlign: "center",
					marginTop: "7vh",
					fontSize: "68px",
					fontFamily: "Lato, sans-serif",
					fontWeight: "600",
					fontStyle: "semibold",
					color: "grey"
				}}
			>
				Graphs
			</h1>
			<ContaminantBarChart />
		</div>
	);
};

export default Graphs;
