import React, { useEffect, useState } from 'react';
import { Marker, Popup } from 'react-leaflet';
import { Icon } from 'leaflet';
import 'leaflet/dist/leaflet.css';
import { getAllStreams } from '../services/StreamService.ts';
import { getAllWaterQualitySamples } from '../services/WaterQualitySampleService.ts';
import { Stream } from '../types/Stream';
import { WaterQualitySample } from '../types/WaterQualitySample.ts';

const StreamSourceMarkers: React.FC = () => {
    const [qualityData, setQualityData] = useState<WaterQualitySample[]>([])
    const [streamData, setStreamData] = useState<Stream[]>([])
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        const fetchQuality = async () => {
            try {
                const qualityData = await getAllWaterQualitySamples();
                // console.log('Fetched qualityData:', qualityData); // Log the fetched qualityData
                if (Array.isArray(qualityData)) {
                    setQualityData(qualityData);
                } else {
                    setError('Failed to fetch qualityData');
                }
            } catch (err) {
                console.error('Error fetching qualityData:', err);
                setError('Failed to fetch qualityData');
            } finally {
                setLoading(false);
            }
        };
        fetchQuality();

        const fetchStream = async () => {
            try {
                const streams = await getAllStreams();
                // console.log('Fetched streams:', streams); // Log the fetched streams
                if (Array.isArray(streams)) {
                    setStreamData(streams);
                } else {
                    setError('Failed to fetch streams');
                }
            } catch (err) {
                console.error('Error fetching streams:', err);
                setError('Failed to fetch streams');
            } finally {
                setLoading(false);
            }
        };
        fetchStream();
    })

    // map the quality measurments to their stream
    console.log("Quality", qualityData,"Streams", streamData)
    var streams: Stream[] = [];
    qualityData.forEach(element => {
        const stream = streamData.filter(s => s.station == element.station)[0]
        // console.log("Stream: ", stream, "element:", element)
        if (stream) {
            streams.push(stream)
        }
        else{
            console.log("Stream is undefined!!!")
        }
    });
    console.log("streams with locations:", streams)

    // create a marker for each stream
    return (
        streams.map((stream, i) =>
            <Marker icon={new Icon({ iconUrl: "/images/pin.png", iconSize: [32, 32], iconAnchor: [16, 32] })} position={stream} key={i}>
                <Popup>
                    {stream.locationDescription}
                </Popup>
            </Marker>
        )
    )
}

export default StreamSourceMarkers;