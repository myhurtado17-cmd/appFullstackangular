export const AVAILABLE_SERVICES = [
  'Corte de cabello',
  'Coloración',
  'Manicure',
  'Pedicure',
  'Masaje relajante',
  'Tratamiento facial',
  'Depilación',
  'Barbería',
] as const;

export type AvailableService = (typeof AVAILABLE_SERVICES)[number];
