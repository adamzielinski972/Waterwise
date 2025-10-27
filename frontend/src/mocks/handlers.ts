// src/mocks/handlers.ts
import { rest } from 'msw';

export const handlers = [
    // Mock the lake comments API endpoint
    rest.get('/api/lake-comments', (req, res, ctx) => {
        return res(
            ctx.json([
                {
                    name: 'Lake Superior',
                    sampleDate: '2024-10-01',
                    parameter: 'pH',
                    value: 7.5,
                    resultComment: 'Normal',
                },
                {
                    name: 'Lake Ontario',
                    sampleDate: '2024-10-05',
                    parameter: 'Dissolved Oxygen',
                    value: 8.2,
                    resultComment: 'Normal',
                },
            ]),
        );
    }),
];
