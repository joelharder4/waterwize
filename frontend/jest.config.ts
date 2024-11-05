import type { Config } from 'jest'

const config: Config = {
  testEnvironment: 'jest-fixed-jsdom',
  testEnvironmentOptions: {
    customExportConditions: [''],
  },
  setupFilesAfterEnv: process.env.JEST_DISABLE_INTEGRATION_SETUP ? [] : ['./jest.setup.ts'],
  transform: {
    '^.+\\.tsx?$': 'ts-jest',
    // '^.+\\.jsx?$': '@swc/jest',
  },
  collectCoverageFrom: [
    "src/**/*.{tsx,ts}",
  ],
  coverageReporters: [
    [
      "text",
      { "file": "coverage.txt" }
    ],
    [
      "text-summary",
      { "file": "coverage-summary.txt" }
    ],
    [
      "lcov",
      { "file": "lcov.info" }
    ]
  ],
  transformIgnorePatterns: [
    "<rootDir>/node_modules/(?!react-leaflet)/"
  ],
  moduleNameMapper: {
    "\\.(jpg|jpeg|png|gif|eot|otf|webp|svg|ttf|woff|woff2|mp4|webm|wav|mp3|m4a|aac|oga)$": "<rootDir>/src/tests/__mocks__/fileMock.js",
    "\\.(css|less)$": "<rootDir>/src/tests/__mocks__/fileMock.js"
  }
};

export default config satisfies Config;
