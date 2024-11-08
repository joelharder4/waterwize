import type { Config } from 'jest'

const susModules = ['@react-leaflet', 'react-leaflet'].join('|');

const config: Config = {
  testEnvironment: 'jest-fixed-jsdom',
  testEnvironmentOptions: {
    customExportConditions: [''],
  },
  setupFilesAfterEnv: process.env.JEST_DISABLE_INTEGRATION_SETUP ? [] : ['./jest.integration.setup.ts'],
  transform: {
    '^.+\\.tsx?$': 'ts-jest',
    '^.+\\.jsx?$': 'babel-jest',
  },
  collectCoverageFrom: ["src/**/*.{tsx, ts}"],
  coverageReporters: [
    ["text", { file: "coverage.txt" }],
    ["text-summary", { file: "coverage-summary.txt" }],
    ["lcov", { file: "lcov.info" }],
  ],
  transformIgnorePatterns: [`/node_modules/(?!${susModules})`],
  moduleNameMapper: {
    "\\.(jpg|jpeg|png|gif|eot|otf|webp|svg|ttf|woff|woff2|mp4|webm|wav|mp3|m4a|aac|oga)$": "<rootDir>/src/tests/__mocks__/fileMock.js",
    "\\.(css|less)$": "<rootDir>/src/tests/__mocks__/fileMock.js",
    "react-leaflet": "<rootDir>/src/mocks/reactLeafletMock.tsx", // mock react-leaflet since it doesnt want to work with jest
  }
};

export default config satisfies Config;
