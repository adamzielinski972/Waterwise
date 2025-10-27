// src/setupTests.ts
import '@testing-library/jest-dom'; // For extended DOM matchers

// Mock ResizeObserver
global.ResizeObserver = class {
    callback: ResizeObserverCallback;
    constructor(callback: ResizeObserverCallback) {
        this.callback = callback;
    }
    observe() {}
    unobserve() {}
    disconnect() {}
};
