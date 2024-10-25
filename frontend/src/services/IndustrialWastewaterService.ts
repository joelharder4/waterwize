import { IndustrialWastewater } from "../types/IndustrialWastewater";

const API_URL = "/api/wastewater/industrial-wastewater";
console.log("API_URL", API_URL);

// Retrieve all Industrial Wastewater Entries
export const getAllIndustrialWastewaterEntries = async (): Promise<
  IndustrialWastewater[]
> => {
  console.log("Fetching all entries from: ", API_URL);
  try {
    const response = await fetch(API_URL);
    if (!response.ok) {
      throw new Error(`HTTP error! Status: ${response.status}`);
    }
    const data = await response.json();
    console.log("API response:", data); // Log the response data
    return data;
  } catch (error) {
    console.error("Error fetching Industrial Wastewater entries:", error);
    return [];
  }
};

// get a site by id
// export const getsite = async (id: number): Promise<IndustrialWastewater> => {
//   console.log(
//     `Fetching industrial wastewater entry with id ${id} from:`,
//     `${API_URL}/${id}`
//   ); // Log the full endpoint
//   try {
//     const response = await fetch(`${API_URL}/${id}`);
//     if (!response.ok) {
//       throw new Error(`HTTP error! Status: ${response.status}`);
//     }
//     const data = await response.json();
//     return data;
//   } catch (error) {
//     console.error("Error fetching site:", error);
//     throw error;
//   }
// };
