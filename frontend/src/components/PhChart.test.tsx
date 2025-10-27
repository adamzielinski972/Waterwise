import React from 'react';
import { render, screen, act } from '@testing-library/react';
import '@testing-library/jest-dom';
import MyBarChart from './pHChart';
import { getRecentPHLakes } from '../services/lakeService';

class ResizeObserver {
    observe() {}
    unobserve() {}
    disconnect() {}
}

window.ResizeObserver = ResizeObserver;

jest.mock('../services/lakeService', () => ({
    getRecentPHLakes: jest.fn().mockResolvedValue([
        {
            id: 1,
            name: 'Lake A',
            phLevel: 7.1,
            timestamp: '2024-01-01T00:00:00Z',
        },
        {
            id: 2,
            name: 'Lake B',
            phLevel: 8.2,
            timestamp: '2024-01-02T00:00:00Z',
        },
    ]),
}));

describe('MyBarChart', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('renders loading state', () => {
        (getRecentPHLakes as jest.Mock).mockImplementation(
            () => new Promise(() => {}),
        );

        render(<MyBarChart reload={0} />);

        expect(screen.getByText(/loading/i)).toBeInTheDocument();
    });

    test('renders error message on fetch failure', async () => {
        (getRecentPHLakes as jest.Mock).mockRejectedValue(
            new Error('Fetch failed'),
        );

        await act(async () => {
            render(<MyBarChart reload={0} />);
        });

        expect(
            await screen.findByText(/failed to fetch lakes/i),
        ).toBeInTheDocument();
    });
});
