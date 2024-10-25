import React, { useEffect, useState } from 'react';
import { Marker, Popup } from 'react-leaflet';
import { Icon } from 'leaflet';
import 'leaflet/dist/leaflet.css';
import { getAllStreams } from '../services/StreamService.ts';
// import { getAllWaterQualitySamples } from '../services/WaterQualitySampleService.ts';
import { Stream } from '../types/Stream';
// import { WaterQualitySample } from '../types/WaterQualitySample.ts';

const StreamSourceMarkers: React.FC = () => {
    // const [qualityData, setQualityData] = useState<WaterQualitySample[]>([])
    const [streamData, setStreamData] = useState<Stream[]>([])
    const [iconLocations, setIconLocation] = useState<number[][]>([[0, 0]])
    const [loadingStream, setLoadingStream] = useState(true);
    // const [loadingQuality, setLoadingQuality] = useState(true);
    const [iconsAdded, setIconsAdded] = useState(false);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        // const fetchQuality = async () => {
        //     if (!loadingQuality) {
        //         return;
        //     }
        //     try {
        //         const data = await getAllWaterQualitySamples();
        //         // console.log('Fetched qualityData:', qualityData); // Log the fetched qualityData
        //         if (Array.isArray(data)) {
        //             setQualityData(data);
        //         } else {
        //             setError('Failed to fetch qualityData');
        //             console.log(error)
        //         }
        //     } catch (err) {
        //         console.error('Error fetching qualityData:', err);
        //         setError('Failed to fetch qualityData');
        //     } finally {
        //         setLoadingQuality(false);
        //     }
        // };
        // fetchQuality();

        const fetchStream = async () => {
            if (!loadingStream) {
                return;
            }
            try {
                const streams = await getAllStreams();
                // console.log('Fetched streams:', streams); // Log the fetched streams
                if (Array.isArray(streams)) {
                    setStreamData(streams);
                } else {
                    setError('Failed to fetch streams');
                    console.log(error)
                }
            } catch (err) {
                console.error('Error fetching streams:', err);
                setError('Failed to fetch streams');
            } finally {
                setLoadingStream(false);
            }
        };
        fetchStream();

        // map the streams
        function mapIcons() {
            if (iconsAdded) {
                return;
            }
            if (!loadingStream) {
                if (streamData.length > 0) {
                    // console.log("StreamData", streamData)
                    const locations: number[][] = []
                    streamData.forEach(element => {
                        locations.push([element.latitude, element.longitude])
                    });
                    setIconLocation(locations)
                    setIconsAdded(true)
                }
            }
        }
        mapIcons()
    })

    // map the quality measurments to their stream
    // var streams: number[][] = [[0,0]];
    // streamData.forEach(element => {
    //     streams.push([element.])
    // const stream = streamData.filter(s => s.station == element.station)[0]
    // // console.log("Stream: ", stream, "element:", element)
    // if (stream) {
    //     streams.push(stream)
    // }
    // else{
    //     console.log("Stream is undefined!!!")
    // }
    // });

    // create a marker for each stream
    return (
        iconLocations.map((stream, i) =>
            <Marker icon={new Icon({ iconUrl: "/images/pin.png", iconSize: [32, 32], iconAnchor: [16, 32] })} position={stream} key={i}>
                <Popup>
                    Some info goes here
                </Popup>
            </Marker>
        )
    )
}

export default StreamSourceMarkers;