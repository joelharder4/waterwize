import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom';
import TimePeriodSelector from '../components/TimePeriodSelector.tsx';

describe("Time Period Selector Tests", () => {

    test("testing if choosing dates for time period filter is working", () => {
        render(<TimePeriodSelector />);
    
        expect(screen.getByLabelText(/Start Date/i)).toBeInTheDocument();
      
        expect(screen.getByTestId('date-to')).toHaveTextContent('To');
      
        expect(screen.getByLabelText(/End Date/i)).toBeInTheDocument();

    });

});