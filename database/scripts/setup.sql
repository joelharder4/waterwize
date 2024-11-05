use template_db;

CREATE TABLE IF NOT EXISTS template_db.site
(
    id           INT PRIMARY KEY NOT NULL,
    last_updated DATETIME        NOT NULL,
    owner        VARCHAR(255)    NOT NULL,
    address      VARCHAR(255)    NOT NULL,
    municipality VARCHAR(255)    NOT NULL,
    district     VARCHAR(255)    NOT NULL,
    sector       VARCHAR(255)    NOT NULL
);

CREATE TABLE IF NOT EXISTS template_db.site_location
(
    address   VARCHAR(255) PRIMARY KEY NOT NULL,
    latitude  DECIMAL(11, 8)           NOT NULL,
    longitude DECIMAL(11, 8)           NOT NULL
);

CREATE TABLE IF NOT EXISTS template_db.exceedance
(
    id                      INT PRIMARY KEY NOT NULL,
    site_id                 INT             NOT NULL,
    exceedance_type         VARCHAR(100)    NOT NULL,
    start_date              DATE,
    end_date                DATE,
    contaminant             VARCHAR(255)    NOT NULL,
    contaminant_limit       VARCHAR(255)    NOT NULL,
    contaminant_unit        VARCHAR(50)     NOT NULL,
    limit_frequency         VARCHAR(50)     NOT NULL,
    number_of_exceedances   INT             NOT NULL,
    quantity_minimum        DECIMAL(20, 10) NOT NULL,
    quantity_maximum        DECIMAL(20, 10) NOT NULL,
    internal_action         VARCHAR(500)    NOT NULL, -- Facility action
    external_action         VARCHAR(500)    NOT NULL, -- ministry action
    air_dispersion_modeling TEXT,
    last_updated            DATETIME        NOT NULL,
    FOREIGN KEY (site_id) REFERENCES site (id)
);

CREATE TABLE IF NOT EXISTS template_db.stream
(
    id                   INT PRIMARY KEY NOT NULL,
    last_updated         DATETIME        NOT NULL,
    station              VARCHAR(50)     NOT NULL,
    name                 VARCHAR(100)    NOT NULL,
    latitude             DECIMAL(10, 8)  NOT NULL,
    longitude            DECIMAL(11, 8)  NOT NULL,
    location_description VARCHAR(500)    NOT NULL,
    first_record         YEAR            NOT NULL,
    last_record          YEAR
);

CREATE TABLE IF NOT EXISTS template_db.water_quality_sample
(
    id                    INT PRIMARY KEY NOT NULL,
    last_updated          DATETIME        NOT NULL,
    station               VARCHAR(50)     NOT NULL,
    parameter             VARCHAR(10)     NOT NULL,
    parameter_description VARCHAR(255)    NOT NULL,
    date                  DATE            NOT NULL,
    time                  TIME            NOT NULL,
    field_number          VARCHAR(50)     NOT NULL,
    remark_code           VARCHAR(50)     NOT NULL,
    result                VARCHAR(255)    NOT NULL,
    qualifier             VARCHAR(20)     NOT NULL,
    unit                  VARCHAR(100)    NOT NULL,
    analytical_method     VARCHAR(50)     NOT NULL
);

-- TO BE WORKED ON.
CREATE TABLE IF NOT EXISTS industrial_wastewater
(
    id                    INT PRIMARY KEY NOT NULL,
    last_updated          DATETIME        NOT NULL,
    facility              VARCHAR(255)    NOT NULL,
    company_code          VARCHAR(20)     NOT NULL,
    municipality          VARCHAR(255),
    sample_date           VARCHAR(255),
    control_point         VARCHAR(255),
    control_point_id      VARCHAR(50),
    parameter_name        VARCHAR(255),
    parameter_reported_as VARCHAR(100),
    frequency             VARCHAR(50),
    result_structure      VARCHAR(100),
    component_type        VARCHAR(50),
    value                 DECIMAL(10, 4),
    unit_of_measure       VARCHAR(50),
    regulation            VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS template_db.contaminant
(
    id                INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    contaminant       VARCHAR(255)    NOT NULL,
    unit              VARCHAR(50)     NOT NULL,
    average_minimum   DECIMAL(20, 10) NOT NULL,
    average_maximum   DECIMAL(20, 10) NOT NULL,
    contaminant_limit VARCHAR(255)    NOT NULL
);

CREATE TABLE IF NOT EXISTS template_db.stream_parameter
(
    id             INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    parameter      VARCHAR(255)    NOT NULL,
    parameter_code VARCHAR(255)    NOT NULL,
    unit           VARCHAR(50)     NOT NULL,
    average        DECIMAL(20, 10) NOT NULL
);

DELIMITER //

CREATE PROCEDURE template_db.calculate_contaminant_averages()
BEGIN
    INSERT INTO contaminant (contaminant, unit, average_minimum, average_maximum, contaminant_limit)
    SELECT contaminant,
           ex.contaminant_unit,
           AVG(ex.quantity_minimum),
           AVG(ex.quantity_maximum),
           AVG(ex.contaminant_limit)
    FROM exceedance AS ex
    GROUP BY contaminant, contaminant_unit;
END;

//

CREATE PROCEDURE template_db.calculate_stream_parameter_averages()
BEGIN
    INSERT INTO stream_parameter (parameter, parameter_code, unit, average)
    SELECT wqs.parameter_description,
           wqs.parameter,
           wqs.unit,
           AVG(wqs.result)
    FROM water_quality_sample AS wqs
    WHERE wqs.result != ''
    GROUP BY wqs.parameter, wqs.unit;
END;

//

DELIMITER ;