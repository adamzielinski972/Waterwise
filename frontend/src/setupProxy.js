/* eslint-disable @typescript-eslint/no-unused-vars */
// eslint-disable-next-line @typescript-eslint/no-require-imports
const { createProxyMiddleware } = require('http-proxy-middleware');
module.exports = function (app) {
    app.use(
        '/api',
        createProxyMiddleware({
            target: process.env.BACKEND_PROXY,
            changeOrigin: true, //stop here for original
            // pathRewrite: {
            //     '^/api': '', // remove /api from the request path
            // },
            onProxyReq: (proxyReq, req, res) => {
                console.log('Proxying request to:', 'http://localhost:8080');
                console.log('Original request path:', req.originalUrl);
                console.log('Proxied request path:', proxyReq.path);
            },
            onError: (err, req, res) => {
                console.error('Proxy error:', err);
            },
            onProxyRes: (proxyRes, req, res) => {
                console.log(
                    'Received response from target:',
                    proxyRes.statusCode,
                );
            },
        }),
    );

    app.use(
        '/pythonapi',
        createProxyMiddleware({
            target: process.env.PYTHONAPI_PROXY,
            changeOrigin: true,
            onProxyReq: (proxyReq, req, res) => {
                console.log('Proxying request to:', 'http://localhost:5000');
                console.log('Original request path:', req.originalUrl);
                console.log('Proxied request path:', proxyReq.path);
            },
            onError: (err, req, res) => {
                console.error('Proxy error:', err);
            },
            onProxyRes: (proxyRes, req, res) => {
                console.log(
                    'Received response from target:',
                    proxyRes.statusCode,
                );
            },
        }),
    );
};
