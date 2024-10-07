import React from "react";

const Home: React.FC = () => {
    return (
        <div>
            <div style={{
                position: "static",
                width: "full",
                height: "100vh",
                margin: "0",
                backgroundImage: 'url("/images/no-swimming.png")',
                backgroundRepeat: "no-repeat",
                backgroundSize: "cover",
                overflowX: "hidden",
            }}>
                <div style={{margin: "10px 15vw"}}>
                    {/* logo here */}
                    <h1 style={{color: "white", fontSize: "64px"}}>WaterWize</h1>
                </div>
            </div>

            <div style={{}}>
                <h1>Yippee</h1>
                This is the next section
            </div>
        </div>
    );
}

export default Home;