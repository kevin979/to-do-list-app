export class statusData {
  statusId: string
  statusName: string
  statusColor: string
  statusActive: string
  statusOrder: number

  constructor(
    statusId: string,
    statusName: string,
    statusColor: string,
    statusActive: string,
    statusOrder: number
  ) {
    this.statusId = statusId
    this.statusName = statusName
    this.statusColor = statusColor
    this.statusActive = statusActive
    this.statusOrder = statusOrder
  }
}
