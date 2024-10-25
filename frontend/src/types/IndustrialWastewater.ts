export interface IndustrialWastewater {
  id: number;
  lastUpdated: Date;
  facility: string;
  companyCode: string;
  municipality: string;
  sampleDate: string;
  controlPoint: string;
  controlPointId: string;
  parameterName: string;
  parameterReportedAs: string;
  frequency: string;
  resultStructure: string;
  componentType: string;
  value: number;
  unitOfMeasure: string;
  regulation: string;
}
