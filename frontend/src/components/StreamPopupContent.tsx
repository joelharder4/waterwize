import React from 'react';
import { WaterQualitySample } from '../types/WaterQualitySample';
import { Stream } from '../types/Stream';

interface StreamProps {
    stream: Stream;
    sample: WaterQualitySample;
}

const StreamPopupContents: React.FC<StreamProps> = ({ stream, sample }) => {
    return (
        <div>
            <b>{stream.name}</b>
            {stream.locationDescription}
            <br />
            Sample information:
            Sample date: {new Date(sample.date).toLocaleDateString()}
            Parameter: {sample.parameter}
            <div>{sample.parameterDescription}</div>
            fieldNumber: {sample.fieldNumber}
            remarkCode: {sample.remarkCode}
            result: {sample.result}
            qualifier: {sample.qualifier}
            unit: {sample.unit}
            analyticalMethod: {sample.analyticalMethod}
        </div>
    )
}

export default StreamPopupContents