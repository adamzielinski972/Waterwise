import React from 'react';
import { render, screen, act } from '@testing-library/react';
import '@testing-library/jest-dom';
import TopChlorideTable from './TopChlorideTable';
import { getTop10ChlorideLakes } from '../services/lakeService'; // Adjust the path as necessary

// Mock the getTop10ChlorideLakes function
jest.mock('../services/lakeService', () => ({
    getTop10ChlorideLakes: jest.fn(),
}));

describe('TopChlorideTable', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('renders multiple lakes correctly', async () => {
        const mockLakes = [
            { id: 1, name: 'Lake 1', chloride: 15, sampleDate: '2023-02-23' },
            { id: 2, name: 'Lake 2', chloride: 20, sampleDate: '2023-06-14' },
            { id: 3, name: 'Lake 3', chloride: 25, sampleDate: '2023-08-10' },
        ];

        (getTop10ChlorideLakes as jest.Mock).mockResolvedValue(mockLakes);

        await act(async () => {
            render(<TopChlorideTable reload={0} />);
        });

        expect(screen.getByText('Lake 1')).toBeInTheDocument();
        expect(screen.getByText('Lake 2')).toBeInTheDocument();
        expect(screen.getByText('Lake 3')).toBeInTheDocument();
    });

    test('displays loading state', async () => {
        (getTop10ChlorideLakes as jest.Mock).mockImplementation(
            () => new Promise(() => {}),
        );

        await act(async () => {
            render(<TopChlorideTable reload={0} />);
        });

        expect(screen.getByText('Loading...')).toBeInTheDocument();
    });

    test('displays error message on fetch failure', async () => {
        (getTop10ChlorideLakes as jest.Mock).mockRejectedValue(
            new Error('Failed to fetch lakes'),
        );

        await act(async () => {
            render(<TopChlorideTable reload={0} />);
        });

        expect(screen.getByText('Failed to fetch lakes')).toBeInTheDocument();
    });
});
