// TableComponents.test.js
import React from 'react';
import { render, screen } from '@testing-library/react';
import '@testing-library/jest-dom/extend-expect';
import {
    Table,
    TableHeader,
    TableBody,
    TableFooter,
    TableHead,
    TableRow,
    TableCell,
    TableCaption,
} from './Table';

describe('Table Component Suite', () => {
    test('renders Table with the correct classes', () => {
        render(<Table data-testid="table">Table Content</Table>);
        const table = screen.getByTestId('table');

        expect(table).toBeInTheDocument();
        expect(table).toHaveClass('w-full caption-bottom text-sm');
    });

    test('renders TableHeader with the correct classes', () => {
        render(
            <TableHeader data-testid="table-header">
                Header Content
            </TableHeader>,
        );
        const tableHeader = screen.getByTestId('table-header');

        expect(tableHeader).toBeInTheDocument();
        expect(tableHeader).toHaveClass('[&_tr]:border-b');
    });

    test('renders TableBody with the correct classes', () => {
        render(<TableBody data-testid="table-body">Body Content</TableBody>);
        const tableBody = screen.getByTestId('table-body');

        expect(tableBody).toBeInTheDocument();
        expect(tableBody).toHaveClass('[&_tr:last-child]:border-0');
    });

    test('renders TableFooter with the correct classes', () => {
        render(
            <TableFooter data-testid="table-footer">
                Footer Content
            </TableFooter>,
        );
        const tableFooter = screen.getByTestId('table-footer');

        expect(tableFooter).toBeInTheDocument();
        expect(tableFooter).toHaveClass(
            'border-t bg-muted/50 font-medium [&>tr]:last:border-b-0',
        );
    });

    test('renders TableRow with the correct classes', () => {
        render(<TableRow data-testid="table-row">Row Content</TableRow>);
        const tableRow = screen.getByTestId('table-row');

        expect(tableRow).toBeInTheDocument();
        expect(tableRow).toHaveClass(
            'border-b transition-colors hover:bg-muted/50 data-[state=selected]:bg-muted',
        );
    });

    test('renders TableHead with the correct classes', () => {
        render(<TableHead data-testid="table-head">Head Content</TableHead>);
        const tableHead = screen.getByTestId('table-head');

        expect(tableHead).toBeInTheDocument();
        expect(tableHead).toHaveClass(
            'text-lg h-12 px-4 text-left align-middle font-large text-muted-foreground [&:has([role=checkbox])]:pr-0',
        );
    });

    test('renders TableCell with the correct classes', () => {
        render(<TableCell data-testid="table-cell">Cell Content</TableCell>);
        const tableCell = screen.getByTestId('table-cell');

        expect(tableCell).toBeInTheDocument();
        expect(tableCell).toHaveClass(
            'p-4 align-middle [&:has([role=checkbox])]:pr-0',
        );
    });

    test('renders TableCaption with the correct classes', () => {
        render(
            <TableCaption data-testid="table-caption">
                Caption Content
            </TableCaption>,
        );
        const tableCaption = screen.getByTestId('table-caption');

        expect(tableCaption).toBeInTheDocument();
        expect(tableCaption).toHaveClass('mt-4 text-sm text-muted-foreground');
    });
});
