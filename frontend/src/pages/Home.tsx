import React from "react";

const Home: React.FC = () => {
    return (
        <div>
            <div style={
                {overflow: "hidden",
                position: "absolute",
                width: "100vw",
                height: "100vh",
                backgroundImage: 'url("/images/no-swimming.png")',
                backgroundRepeat: "no-repeat",
                backgroundSize: "cover"}
            }>
                <h1>WaterWize</h1>
            </div>

            <div>
                This is the next section
            </div>
        </div>
    );
}

export default Home;