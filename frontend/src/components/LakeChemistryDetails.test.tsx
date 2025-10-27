import React from 'react';
import { render, screen, waitFor, fireEvent } from '@testing-library/react';
import LakeChemistryDetails from './LakeChemistryDetails';
import { getLakeComments } from '../services/lakeService';
import { LakeComment } from '../types/LakeComment';

// mock lakeService function
jest.mock('../services/lakeService');

const mockLakeComments: LakeComment[] = [
    {
        id: 1,
        name: 'Lake A',
        sampleDate: '2023-01-01',
        parameter: 'pH',
        value: 7.0,
        resultComment: 'Normal',
    },
    {
        id: 2,
        name: 'Lake B',
        sampleDate: '2023-01-02',
        parameter: 'Chloride',
        value: 10,
        resultComment: 'Safe',
    },
];

const mockLakeCommentsWithNoComments: LakeComment[] = [
    {
        id: 1,
        name: 'Lake A',
        sampleDate: '2023-01-01',
        parameter: 'pH',
        value: 7.0,
        resultComment: 'No comments available for this lake.',
    },
];

describe('LakeChemistryDetails', () => {
    beforeEach(() => {
        jest.clearAllMocks();
    });

    test('renders loading state initially', async () => {
        (getLakeComments as jest.Mock).mockResolvedValue(mockLakeComments);

        render(<LakeChemistryDetails reload={0} />);
        expect(screen.getByText('Loading...')).toBeInTheDocument();

        await waitFor(() => {
            expect(screen.queryByText('Loading...')).not.toBeInTheDocument();
        });
    });

    test('displays no comments message when there are no comments', async () => {
        (getLakeComments as jest.Mock).mockResolvedValue(
            mockLakeCommentsWithNoComments,
        );

        render(<LakeChemistryDetails reload={0} />);

        await waitFor(() => {
            expect(screen.queryByText('Loading...')).not.toBeInTheDocument();
        });

        fireEvent.click(screen.getByText('Lake A'));

        await waitFor(() => {
            expect(
                screen.getByText('No comments available for this lake.'),
            ).toBeInTheDocument();
        });
    });
});
