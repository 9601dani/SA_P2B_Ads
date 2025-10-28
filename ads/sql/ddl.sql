CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

 CREATE SCHEMA IF NOT EXISTS ad;

 CREATE TYPE ad.ad_type_enum AS ENUM (
   'TEXT',
   'TEXT_IMAGE',
   'VIDEO'
 );

CREATE TYPE ad.ad_status_enum AS ENUM (
   'PENDING_PAYMENT',
   'ACTIVE',
   'REJECTED',
   'EXPIRED'
 );

 CREATE TABLE ad.charge_period_ad (
   id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
   ad_type ad.ad_type_enum NOT NULL,
   duration_days INT NOT NULL,
   cost DECIMAL(10,2) NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   updated_at TIMESTAMP
 );

 CREATE TABLE ad.ad (
   id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
   advertiser_id UUID NOT NULL,
   ad_type ad.ad_type_enum NOT NULL,
   ad_status ad.ad_status_enum NOT NULL,
   content TEXT NOT NULL,
   image_url VARCHAR(255),
   video_url VARCHAR(255),
   total_cost DECIMAL(10,2) NOT NULL,
   start_date TIMESTAMP NOT NULL,
   end_date TIMESTAMP NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   updated_at TIMESTAMP
 );

CREATE TABLE ad.ad_block(
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    cinema_id UUID NOT NULL,
    ad_status ad.ad_status_enum NOT NULL,
    duration_days INTEGER NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    price_paid DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);