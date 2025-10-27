// src/mocks/server.ts
import { setupServer } from 'msw/node'; // Use setupServer for Node.js
import { handlers } from './handlers';

// Set up the mock service worker for Node.js environment
export const server = setupServer(...handlers);
