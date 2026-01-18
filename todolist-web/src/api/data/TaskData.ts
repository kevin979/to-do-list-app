export class taskData {
  taskId: string
  taskTitle: string
  taskContent: string
  statusId: string
  taskActive: string
  taskNotify: string
  taskDueDate: string
  taskOrder: number
  constructor(
    taskId: string,
    taskTitle: string,
    taskContent: string,
    statusId: string,
    taskActive: string,
    taskNotify: string,
    taskDueDate: string,
    taskOrder: number
  ) {
    this.taskId = taskId
    this.taskTitle = taskTitle
    this.taskContent = taskContent
    this.statusId = statusId
    this.taskActive = taskActive
    this.taskNotify = taskNotify
    this.taskDueDate = taskDueDate
    this.taskOrder = taskOrder
  }
}
