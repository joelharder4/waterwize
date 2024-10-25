export interface Stream {
  id: number;
  lastUpdated: Date;
  station: string;
  name: string;
  latitude: number;
  longitude: number;
  locationDescription: string;
  firstRecord: Date;
  lastRecord: Date;
}
