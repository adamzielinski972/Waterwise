module.exports = {
    // Other Jest configurations...
    reporters: [
        'default',
        [
            'jest-junit',
            {
                outputDirectory: './', // Adjust if needed
                outputName: 'junit.xml', // This should match what you're using in CI
            },
        ],
    ],
};
