use template_db;

CREATE TABLE IF NOT EXISTS Air_Emissions_By_Site (
    id INT PRIMARY KEY,
    last_updated DATETIME,
    facility_owner VARCHAR(255),
    site_address VARCHAR(255),
    site_municipality VARCHAR(100),
    sector VARCHAR(100),
    district VARCHAR(100),
    contaminant VARCHAR(100),
    type_of_exceedance VARCHAR(100),
    exceedance_start_date DATE,
    exceedance_end_date DATE,
    contaminant_limit DECIMAL(20, 10),
    contaminant_unit VARCHAR(50),
    limit_frequency VARCHAR(50),
    no_of_exceedances INT,
    quantity_minimum DECIMAL(20, 10),
    quantity_maximum DECIMAL(20, 10),
    facility_action VARCHAR(1000),
    ministry_action VARCHAR(100),
    air_dispersion_modeling TEXT
);

CREATE TABLE IF NOT EXISTS Industrial_Wastewater_By_Facility (
    id INT PRIMARY KEY,
    last_updated DATETIME,
    sector VARCHAR(255),
    works_name VARCHAR(255),
    company_code VARCHAR(20),
    municipality VARCHAR(255),
    sample_date VARCHAR(255),
    control_point_name VARCHAR(255),
    control_point_id VARCHAR(50),
    parameter_name VARCHAR(255),
    parameter_reported_as VARCHAR(100),
    frequency VARCHAR(50),
    result_structure VARCHAR(100),
    component_type VARCHAR(50),
    value DECIMAL(10, 4),
    unit_of_measure VARCHAR(50),
    regulation VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS Stream_Water_Quality (
    id INT PRIMARY KEY,
    last_updated DATETIME,
    station VARCHAR(50),
    parm VARCHAR(10),
    parm_description VARCHAR(255),
    year INT,
    date_yyyymmdd DATE,
    time_hh_mm TIME,
    field_no VARCHAR(50),
    remark_code VARCHAR(50),
    result VARCHAR(255),
    valuqualifi VARCHAR(20),
    units VARCHAR(100),
    analmethod VARCHAR(50)
);