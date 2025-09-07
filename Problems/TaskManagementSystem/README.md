Task - CRUD operations
Task(id, title, desc, due date, priority, status, taskHistory)
TaskHistory(taskId, taskEvent)
TaskEvent(taskId, User, Status, Priority, Timestamp)
Reminders (id, Task, Time, User)
Priority (Enum - High, Medium, Low)
Status (Enum - Not Stsarted, In Progress, Completed)
Users(id, name)

TaskManager(List<Tasks>, List<Users>) -> single instance -> singleton pattern
- createTask(title, desc, due date, priority)
- remindUser(task,user)
- assignTask(task, user)
- addEvent(User, Status, Priority)
- updateStatus(task, status)
- updatePriority(task, priority)

Task
- assignTask(user)
- addEvent(User, Status, Priority)
- updateStatus(status)
- updatePriority(priority)



Tasks can be assigned
Filtering and seearching tasks
mark task as completed
task history