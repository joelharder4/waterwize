import React from 'react';
import { render, screen, waitFor } from '@testing-library/react';
import '@testing-library/jest-dom';
import Home from '../pages/Home';
import { BrowserRouter as Router } from 'react-router-dom';


it('creates markers for various streams and air emission facilities', async () => {
  render(
    <Router>
      <Home />
    </Router>
  );

  const markers = await waitFor(() => screen.getAllByTestId('Marker'));

  expect(markers.length).toBe(3);
});


it('verifies the presence of facility emission data', async () => {
  render(
    <Router>
      <Home />
    </Router>
  );

  const popups = await waitFor(() => screen.getAllByTestId('Popup'));
  expect(popups.length).toBeGreaterThan(0);

  expect(popups[0]).toHaveTextContent(/Site:\s*1/i);
  expect(popups[0]).toHaveTextContent(/at:\s*45 Van Kirk Dr/i);
  expect(popups[0]).toHaveTextContent(/Owner:\s*Aecon Construction and Materials Limited/i);
  expect(popups[0]).toHaveTextContent(/Type:\s*BENZO\[A\]PYRENE/i);
  expect(popups[0]).toHaveTextContent(/Minimum:\s*0.0000198 µg\/m≥/i);
  expect(popups[0]).toHaveTextContent(/Maximum:\s*0.0000198 µg\/m≥/i);
  expect(popups[0]).toHaveTextContent(/Start Date:\s*7\/1\/2016/i);
  expect(popups[0]).toHaveTextContent(/End Date:\s*12\/31\/2016/i);
});
