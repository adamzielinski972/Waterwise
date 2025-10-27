import React from 'react';
import { render, screen, act } from '@testing-library/react';
import '@testing-library/jest-dom';
import PhTnTable from './PhTnTable';
import { getAllLakes } from '../services/lakeService';

// Mock the getAllLakes function to return a set of lakes
jest.mock('../services/lakeService', () => ({
    getAllLakes: jest.fn().mockResolvedValue([
        {
            id: 1,
            text: 'Test Note 1',
            color: '#ffffff',
            status: 'Not Started',
            dueDate: '2024-09-24',
        },
        {
            id: 2,
            text: 'Test Note 2',
            color: '#ffffff',
            status: 'In Progress',
            dueDate: '2024-10-01',
        },
    ]),
}));

describe('PhTnTable', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('renders loading state', () => {
        (getAllLakes as jest.Mock).mockImplementation(
            () => new Promise(() => {}),
        );

        render(<PhTnTable reload={0} />);

        expect(screen.getByText(/loading/i)).toBeInTheDocument();
    });

    test('renders error message on fetch failure', async () => {
        (getAllLakes as jest.Mock).mockRejectedValue(new Error('Fetch failed'));

        await act(async () => {
            render(<PhTnTable reload={0} />);
        });

        expect(
            await screen.findByText(/failed to fetch lakes/i),
        ).toBeInTheDocument();
    });

    test('renders pH vs TN lakes correctly after fetching', async () => {
        const mockLakes = [
            { id: 1, name: 'Lake 1', pH: 3, tn: 5, sampleDate: '2023-02-23' },
            { id: 2, name: 'Lake 2', pH: 6, tn: 10, sampleDate: '2023-06-14' },
        ];

        (getAllLakes as jest.Mock).mockResolvedValue(mockLakes);

        await act(async () => {
            render(<PhTnTable reload={0} />);
        });

        expect(screen.getByText('pH vs TN of Lakes')).toBeInTheDocument();
        expect(screen.getByText('Lake 1')).toBeInTheDocument();
        expect(screen.getByText('Lake 2')).toBeInTheDocument();
    });
});
