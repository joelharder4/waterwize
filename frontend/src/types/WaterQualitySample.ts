export interface WaterQualitySample {
  id: number;
  lastUpdated: Date;
  station: string;
  parameter: string;
  parameterDescription: string;
  date: Date;
  time: Date;
  fieldNumber: string;
  remarkCode: string;
  result: string;
  qualifier: string;
  unit: string;
  analyticalMethod: string;
}
