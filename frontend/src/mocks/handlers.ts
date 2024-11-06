import { http, HttpResponse } from 'msw';
 
export const handlers = [
  http.get('/api/stream-quality/samples', () => {
    return HttpResponse.json([
      {
        id: 1,
        lastUpdated: "2024-10-03T21:30:16.000+00:00",
        station: "11000100502",
        date: "2016-01-11",
        fieldNumber: "C226442",
        parameter: "AGUT",
        parameterDescription: "SILVER,   UNFILTERED TOTAL",
        qualifier: "+/-6.0",
        remarkCode: "",
        result: "-3.51",
        time: "14:00:00",
        unit: "MICROGRAM PER LITER",
        analyticalMethod: "E3497"
      },
      {
        id: 2,
        lastUpdated: "2024-10-03T21:30:16.000+00:00",
        station: "11000100502",
        parameter: "ALKT",
        parameterDescription: "ALKALINITY, TOTAL",
        date: "2016-01-11",
        time: "14:00:00",
        fieldNumber: "C226442",
        remarkCode: "",
        result: "86.6",
        qualifier: "",
        unit: "MILLIGRAM PER LITER",
        analyticalMethod: "E3218A"
      },
      {
        id: 4,
        lastUpdated: "2024-10-03T21:30:16.000+00:00",
        station: "11000100502",
        parameter: "BAUT",
        parameterDescription: "BARIUM,  UNFILTERED TOTAL",
        date: "2016-01-11",
        time: "14:00:00",
        fieldNumber: "C226442",
        remarkCode: "",
        result: "31.6",
        qualifier: "+/-3.2",
        unit: "MICROGRAM PER LITER",
        analyticalMethod: "E3497"
      },
      {
        id: 3,
        lastUpdated: "2024-10-03T21:30:16.000+00:00",
        station: "11000100502",
        parameter: "ALUT",
        parameterDescription: "ALUMINIUM, UNFILTERED TOTAL",
        date: "2016-01-11",
        time: "14:00:00",
        fieldNumber: "C226442",
        remarkCode: "",
        result: "765",
        qualifier: "+/-77",
        unit: "MICROGRAM PER LITER",
        analyticalMethod: "E3497"
      },
    ]);
  }),


  http.get('/api/stream-quality-monitoring/streams', () => {
    return HttpResponse.json([
      {
        id: 1,
        lastUpdated: "2024-10-22T12:58:45.000+00:00",
        station: "01000001201",
        name: "Lake Superior",
        latitude: 48.34084,
        longitude: -89.195076,
        locationDescription: "East Of Mission Bay Dredge Disposal",
        firstRecord: "1985",
        lastRecord: "1995"
      },
      {
        id: 2,
        lastUpdated: "2024-10-22T12:58:45.000+00:00",
        station: "01000001301",
        name: "Lake Superior (Nipigon Bay)",
        latitude: 48.95746,
        longitude: -88.24702,
        locationDescription: "600 Meters North Of Red Rock",
        firstRecord: "1985",
        lastRecord: "1986"
      },
      {
        id: 3,
        lastUpdated: "2024-10-22T12:58:45.000+00:00",
        station: "01000001501",
        name: "Lake Superior",
        latitude: 48.926384,
        longitude: -88.18015,
        locationDescription: "2000 Meters Ne Of Burnt Island",
        firstRecord: "1985",
        lastRecord: "1986"
      },
    ]);
  }),

  
  http.get('/api/air-emissions/exceedances', () => {
    return HttpResponse.json([
      {
        id: 1,
        siteId: 1,
        exceedanceType: "Legislation Non-Compliance",
        startDate: "2016-07-01T00:00:00.000+00:00",
        endDate: "2016-12-31T00:00:00.000+00:00",
        contaminant: "BENZO[A]PYRENE",
        contaminantLimit: 0.00001,
        contaminantUnit: "µg/m≥",
        limitFrequency: "annual avg",
        numberOfExceedances: 1,
        quantityMinimum: 0.0000198,
        quantityMaximum: 0.0000198,
        internalAction: "Other",
        externalAction: "Assessment underway",
        airDispersionModeling: "Based on Air Dispersion Modeling"
      },
      {
        id: 2,
        siteId: 2,
        exceedanceType: "Legislation Non-Compliance",
        startDate: "2016-01-01T00:00:00.000+00:00",
        endDate: "2016-01-31T00:00:00.000+00:00",
        contaminant: "OPACITY",
        contaminantLimit: 20,
        contaminantUnit: "%",
        limitFrequency: "6min avg",
        numberOfExceedances: 31,
        quantityMinimum: 21,
        quantityMaximum: 100,
        internalAction: "Additional Monitoring Underway; Conducting Study; Other",
        externalAction: "Director's Order Issued; Other Abatement Action Taken",
        airDispersionModeling: ""
      },
      {
        id: 3,
        siteId: 3,
        exceedanceType: "Legislation Non-Compliance",
        startDate: "2016-02-01T00:00:00.000+00:00",
        endDate: "2016-02-29T00:00:00.000+00:00",
        contaminant: "OPACITY",
        contaminantLimit: 20,
        contaminantUnit: "%",
        limitFrequency: "6min avg",
        numberOfExceedances: 10,
        quantityMinimum: 21,
        quantityMaximum: 100,
        internalAction: "Additional Monitoring Underway; Conducting Study; Other",
        externalAction: "Director's Order Issued; Other Abatement Action Taken",
        airDispersionModeling: ""
      },
    ]);
  }),


  http.get('/api/air-emissions/contaminants', () => {
    return HttpResponse.json([
      {
        id: 1,
        contaminant: "1,3 BUTADIENE",
        unit: "µg/m≥",
        averageMinimum: 3.14,
        averageMaximum: 3.14,
        contaminantLimit: 2
      },
      {
        id: 2,
        contaminant: "AMMONIA",
        unit: "µg/m≥",
        averageMinimum: 996,
        averageMaximum: 996,
        contaminantLimit: 100
      },
      {
        id: 3,
        contaminant: "BENZENE",
        unit: "µg/m≥",
        averageMinimum: 2.6335,
        averageMaximum: 2.7728333333,
        contaminantLimit: 0.45
      },
    ]);
  }),

  http.get('/api/air-emissions/site-locations/:address', (req) => {
    const { address } = req.params;

    return HttpResponse.json({
      address: address,
      latitude: 43.269012,
      longitude: -79.79483,
    });
  }),


  http.get('/api/air-emissions/sites/:id', (req) => {
    const { id } = req.params;

    return HttpResponse.json({
      id: id,
      district: "Hamilton Peel",
      address: "45 Van Kirk Dr",
      lastUpdated: "2024-10-03T21:27:02.000+00:00",
      municipality: "Brampton",
      owner: "Aecon Construction and Materials Limited",
      sector: "Miscellaneous Industrial",
    });
  }),
];
