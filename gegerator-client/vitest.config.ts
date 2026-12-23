import { defineConfig } from 'vitest/config'

export default defineConfig({
  // resolve the 'src/...' imports from tsconfig.json when running vitest directly
  resolve: { tsconfigPaths: true },
  test: {
    // load this file before running tests to provide Angular JIT compiler
    setupFiles: ['./src/test-setup.ts'],
    globals: true,
    // ignore legacy/obsolete test files and node_modules tests
    exclude: [
      'test-waiting-migration/**', 
      'node_modules/**'
    ],

    // optmimizations suggested by Perplexity AI
    environment: 'happy-dom',
    css: false
  }
})
