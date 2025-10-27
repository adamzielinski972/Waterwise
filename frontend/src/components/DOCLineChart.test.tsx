import React from 'react';
import { render, screen, waitFor, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import LakeDOCChart from './DOCLineChart';
import { getAllLakesDOC } from '../services/lakeService';
import { LakeDOC } from '../types/LakeDOC';

jest.mock('../services/lakeService');

const mockLakeData: LakeDOC[] = [
    {
        id: 1,
        name: 'Lake 1',
        doc: 0.8,
        sampleDate: '2023-10-01',
    },
    {
        id: 2,
        name: 'Lake 1',
        doc: 1.1,
        sampleDate: '2023-10-02',
    },
    {
        id: 3,
        name: 'Lake 2',
        doc: 1.3,
        sampleDate: '2023-10-01',
    },
    {
        id: 4,
        name: 'Lake 2',
        doc: 1.7,
        sampleDate: '2023-10-02',
    },
];

describe('LakeDOCChart Component', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('displays loading state initially', async () => {
        (getAllLakesDOC as jest.Mock).mockResolvedValue(mockLakeData);
        render(<LakeDOCChart reload={0} />);

        // Check if loading state is displayed
        expect(screen.getByText(/loading/i)).toBeInTheDocument();
        await waitFor(() =>
            expect(screen.queryByText(/loading/i)).not.toBeInTheDocument(),
        );
    });

    test('renders data in the multi-select dropdown', async () => {
        (getAllLakesDOC as jest.Mock).mockResolvedValue(mockLakeData);

        render(<LakeDOCChart reload={0} />);

        await waitFor(() => {
            // Ensure each lake name appears as an option in the multi-select dropdown
            mockLakeData.forEach((lake) => {
                expect(screen.getByText(lake.name)).toBeInTheDocument();
            });
        });
    });

    test('fetches and displays data correctly', async () => {
        (getAllLakesDOC as jest.Mock).mockResolvedValue(mockLakeData);
        render(<LakeDOCChart reload={0} />);

        await waitFor(() => {
            expect(
                screen.getByText(
                    /Lake DOC Over Time of 10 Most Recent Samples/i,
                ),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 1' }),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 2' }),
            ).toBeInTheDocument();
        });
    });

    test('handles API error and displays error message', async () => {
        (getAllLakesDOC as jest.Mock).mockRejectedValue(
            new Error('Failed to fetch'),
        );

        render(<LakeDOCChart reload={0} />);

        await waitFor(() => {
            expect(
                screen.getByText(/failed to fetch lakes/i),
            ).toBeInTheDocument();
        });
    });

    test('updates chart data when a different lake is selected', async () => {
        (getAllLakesDOC as jest.Mock).mockResolvedValue(mockLakeData);
        render(<LakeDOCChart reload={0} />);

        await waitFor(() => {
            expect(
                screen.getByRole('option', { name: 'Lake 1' }),
            ).toBeInTheDocument();
            expect(
                screen.getByRole('option', { name: 'Lake 2' }),
            ).toBeInTheDocument();
        });

        const select = screen.getByLabelText(
            /select lake/i,
        ) as HTMLSelectElement;
        fireEvent.change(select, { target: { value: 'Lake 2' } });
        expect(select.value).toBe('Lake 2');
    });
});
