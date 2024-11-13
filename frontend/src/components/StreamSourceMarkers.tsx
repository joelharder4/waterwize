import React, { useEffect, useState } from 'react';
import { Marker, Popup } from 'react-leaflet';
import { Icon } from 'leaflet';
import 'leaflet/dist/leaflet.css';
import {getAllSampledStreams} from '../services/StreamService';
import { Stream } from '../types/Stream';
// import { WaterQualitySample } from "../types/WaterQualitySample";
// import {getAllStreamParameters} from "../services/StreamParameterService";
// import {StreamParameter} from "../types/StreamParameter";

const StreamSourceMarkers: React.FC = () => {
    //const [qualityData, setQualityData] = useState<WaterQualitySample[]>([])
    const [streamData, setStreamData] = useState<Stream[]>([])
    //const [streamSampleData, setStreamSampleData] = useState<WaterQualitySample[]>([])
    //const [streamParameterData, setStreamParameterData] = useState<StreamParameter[]>([])
    //const [iconLocations, setIconLocation] = useState<number[][]>([[0, 0]])
    const [loadingStream, setLoadingStream] = useState(true);
    //const [loadingSamples, setLoadingSamples] = useState(true);
    // const [loadingStreamParameter, setLoadingStreamParameter] = useState<boolean>(true)
    //const [loadingQuality, setLoadingQuality] = useState(true);
    const [iconsAdded, setIconsAdded] = useState(false);
    const [markers, setMarkers] = useState([])
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        /*
        const fetchQuality = async () => {
            if (!loadingQuality) {
                return;
            }
            try {
                const data = await getAllWaterQualitySamples();
                // console.log('Fetched qualityData:', qualityData); // Log the fetched qualityData
                if (Array.isArray(data)) {
                    if (data.length > 0) {
                        setQualityData(data);
                    } else { return }
                } else {
                    setError('Failed to fetch qualityData');
                    console.log(error)
                }
            } catch (err) {
                console.error('Error fetching qualityData:', err);
                setError('Failed to fetch qualityData');
            } finally {
                setLoadingQuality(false);
            }
        };
        fetchQuality();
         */

        const fetchStream = async () => {
            if (!loadingStream) {
                return;
            }
            try {
                const streams = await getAllSampledStreams();
                // console.log('Fetched streams:', streams); // Log the fetched streams
                if (Array.isArray(streams)) {
                    if (streams.length > 0) {
                        setStreamData(streams);
                    }
                    else { return }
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
        fetchStream()

        /*
        const fetchSamples = async () => {
            if (!loadingSamples || loadingStream) {
                return;
            }

            await Promise.all(streamData.map((stream) => {
                try {
                    const sample = getWaterQualitySampleForStation(stream.station);
                    if (sample) {
                         setStreamSampleData([...streamSampleData, sample])
                    } else {
                        setError('Failed to fetch a stream sample');
                        console.log(error)
                    }
                } catch (err) {
                    console.error('Error fetching stream samples:', err);
                    setError('Failed to fetch stream samples');
                } finally {
                    setLoadingSamples(false);
                }
            }))

        };
        fetchSamples()
        */

        /*
        const fetchStreamParameters = async () => {
            if (!loadingStreamParameter) {
                return;
            }
            try {
                const streamParameterData = await getAllStreamParameters();
                if (Array.isArray(streamParameterData)) {
                    if (streamParameterData.length > 0) {
                        setStreamParameterData(streamParameterData);
                        console.log("STREAM PARAMETER DATA FOUND:")
                        console.log(streamParameterData)
                    }
                    else { return }
                } else {
                    setError('Failed to fetch stream parameter data');
                    console.log(error)
                }
            } catch (err) {
                console.error('Error fetching stream parameter data:', err);
                setError('Failed to fetch stream parameter data');
            } finally {
                setLoadingStreamParameter(false);
            }
        };
        fetchStreamParameters()
        */

        // map the streams
        const mapIcons = async () => {
            if (iconsAdded) {
                return;
            }
            //if (!loadingStream && !loadingSamples && streamData.length > 0) {
            if (!loadingStream && streamData.length > 0) {
                const marks = await Promise.all(streamData.map((stream) => {
                    try {

                        // Fetch a sample taken from this stream
                        // const sample = streamSampleData.find(
                        //    (sample) => sample.station === stream.station);

                        return (
                            <Marker icon={new Icon({iconUrl: "/images/pin.png", iconSize: [32, 32], iconAnchor: [16, 32]})}
                                    position={[stream.latitude, stream.longitude]}
                                    key={stream.id}>
                                <Popup>
                                    <b>Stream:</b> {stream.name}
                                    <br/>
                                    <b>Description:</b> {stream.locationDescription}
                                    <br/>
                                    <b>Station ID:</b> {stream.station}
                                    <br/>
                                </Popup>
                            </Marker>
                        )

                        //console.log(i, " -COORDS:", stream.latitude, stream.longitude)
                    } catch (error) {
                        console.log(error)
                        return;
                    }
                }))
                setMarkers(marks)
                setIconsAdded(true)
            }
        }
        mapIcons()
    })

    return (<>
        {markers}
    </>);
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

    /*
    // create a marker for each stream
    const markers = qualityData.map((qual, i) => {
        const station = streamData.filter((stream) => stream.station === qual.station)[0];
        if (!(station === undefined)) {
            // console.log(station);
            <Marker icon={new Icon({ iconUrl: "/images/pin.png", iconSize: [32, 32], iconAnchor: [16, 32] })}
                position={[station.latitude, station.longitude]}
                key={i}>
                <Popup>
                    Stream Info
                    { <StreamPopupContents>
                        stream={station}
                        sample={qual}
                    </StreamPopupContents>}
                </Popup>
            </Marker>
        }
        // console.log("Water Quality Data enty: ", qual, " has no entry in streams")
    }).filter((m) => !(m === undefined))
    // console.log(markers) */

}

export default StreamSourceMarkers;