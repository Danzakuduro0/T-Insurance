config.set({
    client: {
        ...config.client,
        mocha: { ...config.client.mocha, timeout: 10000 },
    },
});
