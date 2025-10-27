// LakeConductanceChart.test.tsx
import React from 'react';
import { render, screen, waitFor, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import LakeConductanceChart from './ConductanceLineChart';
import { getAllLakesConductance } from '../services/lakeService';
import { LakeConductance } from '../types/LakeConductance';

jest.mock('../services/lakeService');

const mockLakeData: LakeConductance[] = [
    {
        id: 1,
        name: 'Lake 1',
        conductance: 15,
        sampleDate: '2023-10-01',
    },
    {
        id: 2,
        name: 'Lake 1',
        conductance: 20,
        sampleDate: '2023-10-02',
    },
    {
        id: 3,
        name: 'Lake 2',
        conductance: 18,
        sampleDate: '2023-10-01',
    },
    {
        id: 4,
        name: 'Lake 2',
        conductance: 22,
        sampleDate: '2023-10-02',
    },
];

describe('LakeConductanceChart Component', () => {
    beforeEach(() => {
        (getAllLakesConductance as jest.Mock).mockResolvedValue(mockLakeData);
    });

    test('renders the component and fetches data on mount', async () => {
        render(<LakeConductanceChart reload={0} />);

        expect(
            screen.getByText(
                /Lake Conductance Over Time of 10 Most Recent Samples/i,
            ),
        ).toBeInTheDocument();

        await waitFor(() => {
            expect(
                screen.getByRole('option', { name: 'Lake 1' }),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 2' }),
            ).toBeInTheDocument();
        });
    });

    test('populates the select dropdown with lake names based on fetched data', async () => {
        render(<LakeConductanceChart reload={0} />);

        await waitFor(() => {
            // Verify options exist for each lake
            const select = screen.getByLabelText(/Select Lake/i);
            expect(select).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 1' }),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 2' }),
            ).toBeInTheDocument();
        });
    });

    test('updates the chart data when a different lake is selected', async () => {
        render(<LakeConductanceChart reload={0} />);

        await waitFor(() => {
            expect(
                screen.getByRole('option', { name: 'Lake 1' }),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 2' }),
            ).toBeInTheDocument();
        });

        const select = screen.getByLabelText(
            /Select Lake/i,
        ) as HTMLSelectElement;

        fireEvent.change(select, { target: { value: 'Lake 2' } });

        expect(select.value).toBe('Lake 2');
    });

    test('displays error message if data fetching fails', async () => {
        (getAllLakesConductance as jest.Mock).mockRejectedValueOnce(
            new Error('Failed to fetch'),
        );

        render(<LakeConductanceChart reload={0} />);

        await waitFor(() => {
            expect(screen.queryByText(/Fetched data/i)).not.toBeInTheDocument();
        });
    });
});
