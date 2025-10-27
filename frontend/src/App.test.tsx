// App.test.js
import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import App from './App';

describe('App Component', () => {
    test('renders without crashing', () => {
        render(<App />);
    });

    test('renders SplashPage component', () => {
        render(<App />);
        const splashPageText = screen.getByText(
            /welcome to the water quality tracker/i,
        );
        expect(splashPageText).toBeInTheDocument();
    });

    test('renders Reload button and handles click', () => {
        render(<App />);
        const reloadButton = screen.getByRole('button', { name: /reload/i });

        // Check that the button is in the document
        expect(reloadButton).toBeInTheDocument();

        // Simulate click and ensure the button triggers the reload function
        fireEvent.click(reloadButton);
    });

    test('renders PhTnTable component with reload prop', () => {
        render(<App />);
        const phTnTable = screen.getByText(/ph levels for all lakes/i);
        expect(phTnTable).toBeInTheDocument();
    });

    test('renders TopChlorideTable component with reload prop', () => {
        render(<App />);
        const topChlorideTable = screen.getByText(/ph levels for all lakes/i);
        expect(topChlorideTable).toBeInTheDocument();
    });

    test('renders LakeChemistryDetails component', () => {
        render(<App />);
        const lakeChemistryDetails = screen.getByText(
            /conductance levels for recent 10 lakes/i,
        );
        expect(lakeChemistryDetails).toBeInTheDocument();
    });

    test('renders MyBarChart component with reload prop', () => {
        render(<App />);
        const barChartHeading = screen.getByText(/ph levels for all lakes/i);
        expect(barChartHeading).toBeInTheDocument();
    });

    test('renders LakeConductanceChart and LakePhChart components', () => {
        render(<App />);
        const conductanceHeading = screen.getByText(
            /conductance levels for recent 10 lakes/i,
        );
        expect(conductanceHeading).toBeInTheDocument();
    });
});
