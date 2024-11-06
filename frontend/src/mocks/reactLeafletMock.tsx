import React, { ReactNode, FC } from 'react';

const MapContainer: FC<{ children?: ReactNode }> = ({ children }) => (
    <div data-testid="MapContainer">{children}</div>
);

interface UseMapReturn {
    fitBounds: () => void,
    addControl: () => void,
    removeControl: () => void,
};

const useMap = (): UseMapReturn => ({
    fitBounds: () => {return},
    addControl: () => {return},
    removeControl: () => {return},
});

const TileLayer: FC<{ children?: ReactNode }> = ({ children }) => {
    return <div data-testid="TileLayer" >{children}</div>
};

const Marker: FC<{ children?: ReactNode }> = ({ children }) => (
    <div data-testid="Marker">{children}</div>
);

const Popup: FC<{ children?: ReactNode }> = ({ children }) => (
    <div data-testid="Popup">{children}</div>
);

export { MapContainer, TileLayer, Marker, Popup, useMap };
