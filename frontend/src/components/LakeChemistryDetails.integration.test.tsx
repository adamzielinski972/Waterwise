import React from 'react';
import { render, screen, waitFor } from '@testing-library/react';
import LakeChemistryDetails from './LakeChemistryDetails';

// Fetch the environment variable that controls whether we use the live backend
const useLiveBackend = process.env.REACT_APP_USE_LIVE_BACKEND;
const apiBaseUrl = process.env.REACT_APP_API_BASE_URL;

if (!apiBaseUrl && useLiveBackend) {
    throw new Error(
        'API base URL not defined in environment variables for live backend',
    );
}

// Mock fetch function globally if not using live backend
beforeAll(() => {
    if (!useLiveBackend) {
        global.fetch = jest.fn();
    }
});

// Test case 1: Displays lake names correctly from live backend or mocked data
test('displays lake names correctly', async () => {
    if (useLiveBackend) {
        // Live backend: use actual fetch to get data from the live API
        const response = await fetch(`${apiBaseUrl}/lakes`); // Adjust this endpoint based on your API
        if (!response.ok) {
            throw new Error('Failed to fetch lake comments');
        }
    } else {
        // Mocked data: mock the fetch response
        (global.fetch as jest.Mock).mockResolvedValueOnce({
            json: () =>
                Promise.resolve([
                    {
                        name: 'Lake Superior',
                        sampleDate: '2024-01-01',
                        parameter: 'pH',
                        value: 7.5,
                        resultComment: 'Normal',
                    },
                    {
                        name: 'Lake Ontario',
                        sampleDate: '2024-01-02',
                        parameter: 'Temperature',
                        value: 18.5,
                        resultComment: 'Normal',
                    },
                ]),
            ok: true,
            status: 200,
        });
    }

    render(<LakeChemistryDetails reload={0} />);

    // Wait for the lakes to be rendered
    await waitFor(() => screen.getByText('Lake Superior'));
    await waitFor(() => screen.getByText('Lake Ontario'));

    // Check if lake names appear
    expect(screen.getByText('Lake Superior')).toBeInTheDocument();
    expect(screen.getByText('Lake Ontario')).toBeInTheDocument();
});

// Test case 2: Displays error message when fetch fails
test('displays error message when fetch fails', async () => {
    if (useLiveBackend) {
        // Live backend: simulate a failed fetch (e.g., 500 internal server error)
        global.fetch = jest.fn(() =>
            Promise.reject(new Error('Network Error')),
        );
    } else {
        // Mocked data: simulate a fetch failure
        (fetch as jest.Mock).mockRejectedValueOnce('Failed to fetch data');
    }

    render(<LakeChemistryDetails reload={0} />);

    // Wait for the error message to be rendered
    await waitFor(() => screen.getByText('No lakes available'));

    // Check if the error message is displayed
    expect(screen.getByText('No lakes available')).toBeInTheDocument();
});

// Test case 3: Displays no lakes available message when no data is returned
test('displays no lakes available message when no data is returned', async () => {
    if (useLiveBackend) {
        // Live backend: fetch empty data
        const response = await fetch(`${apiBaseUrl}/lakes`);
        if (!response.ok) {
            throw new Error('Failed to fetch lake comments');
        }
    } else {
        // Mocked data: mock empty data
        (global.fetch as jest.Mock).mockResolvedValueOnce({
            json: () => Promise.resolve([]),
            ok: true,
            status: 200,
        });
    }

    render(<LakeChemistryDetails reload={0} />);

    // Wait for the "No lakes available" message to be rendered
    await waitFor(() => screen.getByText('No lakes available'));

    // Check for the "No lakes available" message
    expect(screen.getByText('No lakes available')).toBeInTheDocument();
});
