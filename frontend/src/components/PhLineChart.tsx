import React, { useEffect, useState } from 'react';
import {
    LineChart,
    Line,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    Legend,
    ResponsiveContainer,
    ReferenceLine,
} from 'recharts';
import { getAllLakesPh } from '../services/lakeService';
import { LakePh } from '../types/LakePh';
import { Reload } from '../types/Reload';

interface LakeDataWithTimestamp extends LakePh {
    timestamp: number;
}

const colorPalette = [
    '#8884d8',
    '#82ca9d',
    '#ffc658',
    '#ff7300',
    '#387908',
    '#ff0000',
    '#00ff00',
    '#0000ff',
    '#ff00ff',
    '#00ffff',
];

const LakePhChart: React.FC<Reload> = ({ reload }) => {
    const [data, setData] = useState<{
        [key: string]: LakeDataWithTimestamp[];
    }>({});
    const [selectedLakes, setSelectedLakes] = useState<string[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const loadLakeData = async () => {
            try {
                setLoading(true);
                const lakeData = await getAllLakesPh();
                console.log('This is the data, ', lakeData);

                const groupedData: { [key: string]: LakeDataWithTimestamp[] } =
                    lakeData.reduce(
                        (acc, lake) => {
                            const lakeName = lake.name;
                            if (!acc[lakeName]) {
                                acc[lakeName] = [];
                            }
                            acc[lakeName].push({
                                ...lake,
                                timestamp: new Date(lake.sampleDate).getTime(),
                            });
                            return acc;
                        },
                        {} as { [key: string]: LakeDataWithTimestamp[] },
                    );

                for (const lakeName in groupedData) {
                    const sortedData = sortByTimeStamp(groupedData[lakeName]);
                    groupedData[lakeName] = get10MostRecentSamples(sortedData);
                }

                setData(groupedData);

                setSelectedLakes(Object.keys(groupedData).slice(0, 1)); // Select the first lake by default
            } catch (error) {
                console.error('Error fetching lake data:', error);
                setError('Failed to fetch lakes');
            } finally {
                setLoading(false);
            }
        };

        loadLakeData();
    }, [reload]);

    const sortByTimeStamp = (
        data: LakeDataWithTimestamp[],
    ): LakeDataWithTimestamp[] => {
        return data.sort((a, b) => a.timestamp - b.timestamp);
    };

    const get10MostRecentSamples = (
        data: LakeDataWithTimestamp[],
    ): LakeDataWithTimestamp[] => {
        return data.slice(-10);
    };

    const handleLakeChange = (event: React.ChangeEvent<HTMLSelectElement>) => {
        const options = event.target.options;
        const selectedLakes = [];
        for (let i = 0; i < options.length; i++) {
            if (options[i].selected) {
                selectedLakes.push(options[i].value);
            }
        }
        setSelectedLakes(selectedLakes);
    };

    if (loading) return <p>Loading...</p>;
    if (error) return <p>{error}</p>;

    return (
        <div>
            <h1>Lake pH Over Time of 10 most recent samples</h1>

            <label htmlFor="lake-select">Select Lakes: </label>
            <select
                id="lake-select"
                multiple
                value={selectedLakes}
                onChange={handleLakeChange}
                style={{ width: '100%', padding: '10px', borderRadius: '5px' }}
            >
                {Object.keys(data).map((lakeName) => (
                    <option key={lakeName} value={lakeName}>
                        {lakeName}
                    </option>
                ))}
            </select>

            <ResponsiveContainer width="100%" height={400}>
                <LineChart>
                    <CartesianGrid strokeDasharray="3 3" />
                    <XAxis
                        dataKey="timestamp"
                        type="number"
                        scale="time"
                        domain={['dataMin', 'dataMax']}
                        tickFormatter={(timestamp) =>
                            new Date(timestamp).toLocaleDateString()
                        }
                    />
                    <YAxis
                        domain={['auto', 8.5]}
                        label={{
                            value: 'pH',
                            angle: -90,
                            position: 'insideLeft',
                        }}
                    />
                    <Tooltip
                        labelFormatter={(timestamp) =>
                            new Date(timestamp).toLocaleDateString()
                        }
                    />
                    <Legend />

                    {selectedLakes.map((lakeName, index) => (
                        <Line
                            key={lakeName}
                            dataKey="ph"
                            data={data[lakeName]}
                            name={lakeName}
                            type="monotone"
                            stroke={colorPalette[index % colorPalette.length]}
                            dot={true}
                        />
                    ))}
                    <ReferenceLine
                        y={8.5}
                        label="Upper Limit (8.5 pH)"
                        stroke="red"
                        strokeDasharray="3 3"
                    />
                    <ReferenceLine
                        y={6.5}
                        label="Lower Limit (6.5 pH)"
                        stroke="blue"
                        strokeDasharray="3 3"
                    />
                </LineChart>
            </ResponsiveContainer>
        </div>
    );
};

export default LakePhChart;
