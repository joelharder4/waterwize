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
    


    // <div>
    //   <h1>WaterWize</h1>
    //   <p>This is a placeholder for the future WaterWize App</p>
    //   <p>
    //     WaterWize aims to provide a simple, intuitive way for people to view the
    //     correlation between Industrial wastewater, air and water quality.
    //     WaterWize provides this through a familiar map based interface which
    //     allows user both get a general idea of pollution in their area and to
    //     drill down on specific sources of pollution that are of interest to
    //     them.
    //   </p>
    //   <p>
    //     We know that pollutants create a constant impact on bodies of water.
    //     These pollutants can come in many forms, including air emissions and
    //     industrial wastewater discharge. But, where do these impacts come from?
    //     What kind of impact occurs when many pollutants are impacting a single
    //     body of water? And what can be done to minimize the impact? With its
    //     intuitive interface and data-driven insights, WaterWize will attract
    //     environmental scientists, regulators, and concerned citizens looking to
    //     make a positive environmental impact. Waterwize gives anyone the
    //     opportunity to explore these factors at their own pace with the use of
    //     various features such as:
    //   </p>
    //   <ul>
    //     <li>
    //       An interactive heat map will be available to visualize pollutants in
    //       the air as well as in bodies of water.
    //     </li>
    //     <li>
    //       The ability to investigate the information on specific sources of
    //       pollution.
    //     </li>
    //     <li>
    //       The user will also be able to search for specific sources and filter
    //       by sources near them.
    //     </li>
    //     <li>
    //       Users will be able to explore the pollution history of sources so that
    //       they can gain an understanding o how pollution has changed over time
    //     </li>
    //     <li>
    //       To explore the correlation between pollutants, a user will be able to
    //       freely explore the impact that occurs when any set of pollutants are
    //       present, and what kind of action is being taken to reduce the impact.
    //     </li>
    //   </ul>
    // </div>
  );
};

// const App: React.FC = () => {
//   return (
//     <div className="App">
//       <h1>TODO Notes Application</h1>
//     </div>
//   );
// };

export default App;
