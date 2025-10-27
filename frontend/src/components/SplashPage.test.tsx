import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import SplashPage from './SplashPage';

describe('SplashPage Component', () => {
    it('renders without crashing', () => {
        render(<SplashPage />);
    });

    it('displays the main heading with the correct text and style', () => {
        render(<SplashPage />);
        const heading = screen.getByRole('heading', {
            name: /welcome to the water quality tracker/i,
        });

        expect(heading).toBeInTheDocument();
        expect(heading).toHaveTextContent(
            'Welcome to the Water Quality Tracker',
        );
        expect(heading).toHaveStyle('font-size: 2.5rem');
    });

    it('displays the first paragraph with correct content and style', () => {
        render(<SplashPage />);
        const firstParagraph = screen.getByText(
            /whether you are a policy maker, environmental scientist/i,
        );

        expect(firstParagraph).toBeInTheDocument();
        expect(firstParagraph).toHaveTextContent(
            'Whether you are a policy maker, environmental scientist, or an industrial ' +
                'facility manager, this app provides powerful insights into the relationship ' +
                'between industrial wastewater discharge and water quality in streams and inland lakes.',
        );
        expect(firstParagraph).toHaveStyle('font-size: 1.2rem');
    });

    it('displays the second paragraph with correct content and style', () => {
        render(<SplashPage />);
        const secondParagraph = screen.getByText(
            /designed to promote transparency and sustainability/i,
        );

        expect(secondParagraph).toBeInTheDocument();
        expect(secondParagraph).toHaveTextContent(
            'Designed to promote transparency and sustainability, ' +
                'it empowers users to track water quality trends over time ' +
                'and pinpoint the impact of industrial activity.',
        );
        expect(secondParagraph).toHaveStyle('font-size: 1.2rem');
    });

    it('applies correct styles to the container', () => {
        render(<SplashPage />);
        const container = screen.getByRole('heading').parentElement;

        expect(container).toHaveStyle('display: flex');
        expect(container).toHaveStyle('flex-direction: column');
        expect(container).toHaveStyle('align-items: center');
        expect(container).toHaveStyle('justify-content: center');
        expect(container).toHaveStyle('padding: 20px');
    });
});
