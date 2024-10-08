import React, { useRef } from "react";
import ChevronDown from "../components/ChevronDown.tsx";

const Home: React.FC = () => {
    const mapRef = useRef<HTMLDivElement>(null);

    const scrollToMap = () => {
        mapRef.current?.scrollIntoView({ behavior: "smooth" });
    }

    return (
        <div>
            <div style={{
                position: "static",
                width: "full",
                minHeight: "100vh",
                margin: "0",
                backgroundImage: 'url("/images/no-swimming.png")',
                backgroundRepeat: "no-repeat",
                backgroundSize: "cover",
                overflowX: "hidden",
                color: "white", // text colour
                boxShadow: "0 0 10px 4px black"
            }}>
                <div style={{margin: "5vh 10vw"}}>
                    {/* logo here */}
                    <h1 style={{fontSize: "68px", fontFamily: "Lato, serif", fontWeight: "600", fontStyle: "semibold"}}>WaterWize</h1>
                </div>

                <p style={{marginLeft: "10vw", marginTop: "55vh", fontSize: "30px", width: "45%", fontFamily: "merriweather-sans, sans-serif"}}>
                    Water quality is a major concern for many people. We provide a simple, intuitive way for anyone to view the correlation between Industrial wastewater, air pollution and water quality.
                </p>

                <div style={{ bottom: "15px", position: "absolute", width: "100%"}}>
                    <div onClick={scrollToMap} style={{flexDirection: "column", display: "flex", justifySelf: "center", width: "fit-content", marginLeft: "auto", marginRight: "auto"}}>
                        <p style={{fontSize: "14px", fontFamily: "merriweather-sans, sans-serif", textAlign: "center", marginBottom: "0", color: "grey"}}>Scroll down</p>
                        <div style={{marginLeft: "auto", marginRight: "auto"}}>
                            <ChevronDown color="grey"/>
                        </div>
                    </div>
                </div>
            </div>

            <div style={{width: "full", minHeight: "100vh"}}>
                <h1 ref={mapRef} style={{textAlign: "center", marginTop: "10vh", fontSize: "68px", fontFamily: "Lato, serif", fontWeight: "600", fontStyle: "semibold", color: "grey"}}>Interactive Map</h1>

                <div style={{
                    width: "70vw",
                    backgroundColor: "#E7F0FF",
                    height: "70vh",
                    marginLeft: "auto",
                    marginRight: "auto",
                    boxShadow: "0 0 10px 4px #D0E3FF",
                }}>
                    {/* map goes here */}
                </div>
                
            </div>
        </div>
    );
}

export default Home;