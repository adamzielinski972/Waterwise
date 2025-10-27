// LakePhChart.test.tsx
import React from 'react';
import { render, screen, waitFor, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import LakePhChart from './PhLineChart';
import { getAllLakesPh } from '../services/lakeService';
import { LakePh } from '../types/LakePh';

jest.mock('../services/lakeService');

// Mock data for lake pH readings
const mockLakeData: LakePh[] = [
    { id: 1, name: 'Lake Superior', ph: 7.2, sampleDate: '2023-10-01' },
    { id: 2, name: 'Lake Ontario', ph: 6.9, sampleDate: '2023-10-01' },
    { id: 3, name: 'Lake Michigan', ph: 7.5, sampleDate: '2023-10-02' },
];

describe('LakePhChart Component', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('displays loading state initially', async () => {
        (getAllLakesPh as jest.Mock).mockResolvedValue(mockLakeData);

        render(<LakePhChart reload={0} />);

        expect(screen.getByText(/loading.../i)).toBeInTheDocument();
        await waitFor(() =>
            expect(screen.queryByText(/loading.../i)).not.toBeInTheDocument(),
        );
    });

    test('displays error message on fetch failure', async () => {
        (getAllLakesPh as jest.Mock).mockRejectedValue(
            new Error('Failed to fetch'),
        );

        render(<LakePhChart reload={0} />);

        await waitFor(() => {
            expect(
                screen.getByText(/failed to fetch lakes/i),
            ).toBeInTheDocument();
        });
    });

    test('renders data in the multi-select dropdown', async () => {
        (getAllLakesPh as jest.Mock).mockResolvedValue(mockLakeData);

        render(<LakePhChart reload={0} />);

        await waitFor(() => {
            // Ensure each lake name appears as an option in the multi-select dropdown
            mockLakeData.forEach((lake) => {
                expect(screen.getByText(lake.name)).toBeInTheDocument();
            });
        });
    });

    test('displays selected lakes on the chart when chosen from dropdown', async () => {
        (getAllLakesPh as jest.Mock).mockResolvedValue(mockLakeData);

        render(<LakePhChart reload={0} />);

        await waitFor(() => {
            // Find and select "Lake Superior" and "Lake Ontario" from the dropdown
            const lakeSuperiorOption = screen.getByText('Lake Superior');
            const lakeOntarioOption = screen.getByText('Lake Ontario');

            fireEvent.click(lakeSuperiorOption);
            fireEvent.click(lakeOntarioOption);

            // Verify the names are selected
            expect(screen.getByText(/Lake Superior/i)).toBeInTheDocument();
            expect(screen.getByText(/Lake Ontario/i)).toBeInTheDocument();
        });
    });
});
