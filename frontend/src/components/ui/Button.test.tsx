import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import { Button } from './Button';

describe('Button Component', () => {
    test('renders with default styles', () => {
        render(<Button>Default Button</Button>);
        const button = screen.getByRole('button', { name: /default button/i });

        expect(button).toBeInTheDocument();
        expect(button).toHaveClass('bg-primary text-primary-foreground');
        expect(button).toHaveClass('h-10 px-4 py-2');
    });

    test('applies the "destructive" variant styles', () => {
        render(<Button variant="destructive">Destructive Button</Button>);
        const button = screen.getByRole('button', {
            name: /destructive button/i,
        });

        expect(button).toHaveClass(
            'bg-destructive text-destructive-foreground',
        );
    });

    test('applies the "outline" variant styles', () => {
        render(<Button variant="outline">Outline Button</Button>);
        const button = screen.getByRole('button', { name: /outline button/i });

        expect(button).toHaveClass('border border-input bg-background');
    });

    test('applies the "lg" size styles', () => {
        render(<Button size="lg">Large Button</Button>);
        const button = screen.getByRole('button', { name: /large button/i });

        expect(button).toHaveClass('h-11 rounded-md px-8');
    });

    test('renders as a Slot component when "asChild" prop is true', () => {
        render(
            <Button asChild>
                <a href="/link">Link Button</a>
            </Button>,
        );
        const link = screen.getByRole('link', { name: /link button/i });

        expect(link).toBeInTheDocument();
        expect(link).toHaveAttribute('href', '/link');
    });

    test('handles click events', () => {
        const handleClick = jest.fn();
        render(<Button onClick={handleClick}>Click Me</Button>);
        const button = screen.getByRole('button', { name: /click me/i });

        fireEvent.click(button);
        expect(handleClick).toHaveBeenCalledTimes(1);
    });

    test('applies custom class names', () => {
        render(<Button className="custom-class">Custom Class Button</Button>);
        const button = screen.getByRole('button', {
            name: /custom class button/i,
        });

        expect(button).toHaveClass('custom-class');
    });
});
