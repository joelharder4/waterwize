import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import Home from '../pages/Home';
import { BrowserRouter as Router } from 'react-router-dom';

describe('Home Page', () => {

    test('renders Home component without crashing', () => {
        render(
            <Router>
                <Home />
            </Router>
        );

        expect(screen.getByText(/WaterWize/i)).toBeInTheDocument();
        expect(screen.getByText(/Water quality is a serious concern/i)).toBeInTheDocument();
        expect(screen.getByText(/We provide a simple, intuitive way for anyone to view the correlation/i)).toBeInTheDocument();
        expect(screen.getByText(/between Industrial wastewater, air pollution and water quality./i)).toBeInTheDocument();
        expect(screen.getByText(/Scroll down/i)).toBeInTheDocument();
        expect(screen.getByText(/Interactive Map/i)).toBeInTheDocument();
        expect(screen.getByLabelText(/Start Date/i)).toBeInTheDocument();
        expect(screen.getByTestId("date-to")).toHaveTextContent("To");
        expect(screen.getByLabelText(/End Date/i)).toBeInTheDocument();
    });

    test('scrolls to map section when "Scroll down" button is clicked', () => {
        render(
            <Router>
                <Home />
            </Router>
        );

        // mock the scrollIntoView function
        window.HTMLElement.prototype.scrollIntoView = jest.fn();

        const scrollButton = screen.getByText(/Scroll down/i);
        fireEvent.click(scrollButton);

        expect(window.HTMLElement.prototype.scrollIntoView).toHaveBeenCalled();
    });

});

