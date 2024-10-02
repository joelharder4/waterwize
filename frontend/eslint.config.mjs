import globals from "globals";
import pluginJs from "@eslint/js";
import tseslint from "typescript-eslint";
import pluginReact from "eslint-plugin-react";


export default [
  {settings: {react: {version: "detect"}}},
  {files: ["**/*.{js,mjs,cjs,ts,jsx,tsx}"]},
  {files: ["**/*.js"], languageOptions: {sourceType: "script"}},
  {languageOptions: { globals: globals.browser }},
  pluginJs.configs.recommended,
  pluginReact.configs.flat.recommended,
  ...tseslint.configs.recommended,
  ...tseslint.configs.stylistic,
  {
    rules: {

      // Disallows variables that are not used.
      "@typescript-eslint/no-unused-vars": "error",

      // Enforces consistent styling of curly braces
      "curly": "error",

      // Warns of variables initialized as undefined
      "no-undef-init": "warn",

      // Disallows the use of ternary operations when simpler alternatives are available.
      "no-unneeded-ternary": "warn",

      // Require the use of the await keyword inside asynchronous functions.
      "require-await": "warn",
    }
  },
];