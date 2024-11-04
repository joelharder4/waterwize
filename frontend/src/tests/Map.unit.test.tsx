import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import Map from '../components/Map';

describe('Map', () => {

    test('renders Map without error', () => {

       render(<Map/>);

       expect(screen.getByTestId('leaflet-map')).toBeInTheDocument();

    })

});
