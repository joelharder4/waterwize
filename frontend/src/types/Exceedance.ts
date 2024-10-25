export interface Exceedance {
  id: number;
  siteId: number;
  exceedanceType: string;
  startDate: Date;
  endDate: Date;
  contaminant: string;
  contaminantLimit: number;
  contaminantUnit: string;
  limitFrequency: string;
  numberOfExceedances: number;
  quantityMinimum: number;
  quantityMaximum: number;
  internalAction: string;
  externalAction: string;
  airDispersionModeling: string;
}
