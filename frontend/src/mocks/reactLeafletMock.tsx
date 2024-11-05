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

const TileLayer: FC = () => <div data-testid="TileLayer" />;

const Marker: FC<{ children?: ReactNode }> = ({ children }) => (
    <div data-testid="Marker">{children}</div>
);

const Popup: FC = () => <div data-testid="Popup" />;

export { MapContainer, TileLayer, Marker, Popup, useMap };
