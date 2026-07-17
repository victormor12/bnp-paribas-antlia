export interface ManualMovement {
  month: number;
  year: number;
  launchNumber: number;
  productCode: string;
  cosifCode: string;
  description: string;
  movementDate: string;
  username: string;
  amount: number;
}

export interface CreateManualMovementRequest {
  month: number;
  year: number;
  productCode: string;
  cosifCode: string;
  description: string;
  amount: number;
}
