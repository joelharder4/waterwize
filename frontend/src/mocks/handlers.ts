import { http, HttpResponse } from 'msw';
 
export const handlers = [
  http.get('https://api.example.com/user', () => {
    return HttpResponse.json({
      firstName: 'John',
      lastName: 'Maverick',
    })
  }),
]

/* 
/api/air-emissions/contaminants
/api/air-emissions/exceedances
/api/stream-quality-monitoring/streams
/api/stream-quality/samples
*/
