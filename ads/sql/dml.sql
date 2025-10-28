INSERT INTO ad.charge_period_ad (ad_type, duration_days, cost)
VALUES
  ('TEXT'::ad.ad_type_enum, 1, 10.00),
  ('TEXT_IMAGE'::ad.ad_type_enum, 3, 25.00),
  ('VIDEO'::ad.ad_type_enum, 7, 50.00);
