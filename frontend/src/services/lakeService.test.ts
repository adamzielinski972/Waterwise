// lakeService.test.ts
import {
    getAllLakes,
    getTop10ChlorideLakes,
    getLakeComments,
    getRecentPHLakes,
    getAllLakesConductance,
    getAllLakesDOC,
    getAllLakesDIC,
    getAllLakesPh,
} from './lakeService';

// Cast `global.fetch` as a jest mock
global.fetch = jest.fn() as jest.Mock;

afterEach(() => {
    jest.clearAllMocks();
});

describe('Lake Service', () => {
    test('getAllLakes fetches all lakes successfully', async () => {
        const mockLakes = [{ name: 'Lake 1' }, { name: 'Lake 2' }];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockLakes,
        });

        const lakes = await getAllLakes();
        expect(fetch).toHaveBeenCalledWith('api/lakes');
        expect(lakes).toEqual(mockLakes);
    });

    test('getTop10ChlorideLakes fetches and sorts top 10 lakes by chloride levels', async () => {
        const mockLakes = [
            { name: 'Lake 1', chloride: 50 },
            { name: 'Lake 2', chloride: 100 },
            { name: 'Lake 3', chloride: 30 },
        ];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockLakes,
        });

        const lakes = await getTop10ChlorideLakes();
        expect(fetch).toHaveBeenCalledWith('api/lakes');
        expect(lakes).toEqual([
            { name: 'Lake 2', chloride: 100 },
            { name: 'Lake 1', chloride: 50 },
            { name: 'Lake 3', chloride: 30 },
        ]);
    });

    test('getLakeComments fetches lake comments successfully', async () => {
        const mockComments = [{ comment: 'Nice lake' }];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockComments,
        });

        const comments = await getLakeComments();
        expect(fetch).toHaveBeenCalledWith('api/lakeComments');
        expect(comments).toEqual(mockComments);
    });

    test('getRecentPHLakes fetches and filters recent pH levels by lake', async () => {
        const mockData = [
            { name: 'Lake 1', sampleDate: '2023-01-01' },
            { name: 'Lake 1', sampleDate: '2023-02-01' },
            { name: 'Lake 2', sampleDate: '2023-01-15' },
        ];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockData,
        });

        const lakes = await getRecentPHLakes();
        expect(fetch).toHaveBeenCalledWith('api/lakes');
        expect(lakes).toEqual([
            { name: 'Lake 1', sampleDate: '2023-02-01' },
            { name: 'Lake 2', sampleDate: '2023-01-15' },
        ]);
    });

    test('getAllLakesConductance fetches conductance data successfully', async () => {
        const mockConductance = [{ name: 'Lake 1', conductance: 120 }];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockConductance,
        });

        const conductance = await getAllLakesConductance();
        expect(fetch).toHaveBeenCalledWith('api/lakes/conductance');
        expect(conductance).toEqual(mockConductance);
    });

    test('getAllLakesDOC fetches and processes DOC data', async () => {
        const mockDOCData = [
            { name: 'Lake 1', sampleDate: '2023-01-01', doc: 10 },
            { name: 'Lake 1', sampleDate: '2023-01-15', doc: 12 },
            { name: 'Lake 2', sampleDate: '2023-02-01', doc: 8 },
        ];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockDOCData,
        });

        const docData = await getAllLakesDOC();
        expect(fetch).toHaveBeenCalledWith('api/lakes/doc');
        expect(docData).toEqual([
            { name: 'Lake 1', sampleDate: '2023-01-15', doc: 12 },
            { name: 'Lake 1', sampleDate: '2023-01-01', doc: 10 },
            { name: 'Lake 2', sampleDate: '2023-02-01', doc: 8 },
        ]);
    });

    test('getAllLakesDIC fetches and processes DIC data', async () => {
        const mockDICData = [
            { name: 'Lake 1', sampleDate: '2023-01-01', dic: 2 },
            { name: 'Lake 1', sampleDate: '2023-01-15', dic: 3 },
            { name: 'Lake 2', sampleDate: '2023-02-01', dic: 1 },
        ];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockDICData,
        });

        const dicData = await getAllLakesDIC();
        expect(fetch).toHaveBeenCalledWith('api/lakes/dic');
        expect(dicData).toEqual([
            { name: 'Lake 1', sampleDate: '2023-01-15', dic: 3 },
            { name: 'Lake 1', sampleDate: '2023-01-01', dic: 2 },
            { name: 'Lake 2', sampleDate: '2023-02-01', dic: 1 },
        ]);
    });

    test('getAllLakesPh fetches and processes pH data', async () => {
        const mockPhData = [
            { name: 'Lake 1', sampleDate: '2023-01-01', ph: 7 },
            { name: 'Lake 1', sampleDate: '2023-02-01', ph: 7.5 },
            { name: 'Lake 2', sampleDate: '2023-01-15', ph: 8 },
        ];
        (fetch as jest.Mock).mockResolvedValueOnce({
            ok: true,
            json: async () => mockPhData,
        });

        const phData = await getAllLakesPh();
        expect(fetch).toHaveBeenCalledWith('api/lakes/ph');
        expect(phData).toEqual([
            { name: 'Lake 1', sampleDate: '2023-02-01', ph: 7.5 },
            { name: 'Lake 1', sampleDate: '2023-01-01', ph: 7 },
            { name: 'Lake 2', sampleDate: '2023-01-15', ph: 8 },
        ]);
    });
});
