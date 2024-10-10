import React from "react";
import { Route, Routes } from "react-router-dom";
import Home from "./pages/Home.tsx";

const App: React.FC = () => {
  return (
    <Routes>
      <Route path="/">
        <Route index element={<Home />} />
      </Route>
    </Routes>
  );
};

export default App;
