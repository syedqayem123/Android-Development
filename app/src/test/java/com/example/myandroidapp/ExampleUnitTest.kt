package com.example.taskmanager

import com.example.taskmanager.data.Priority
import com.example.taskmanager.data.Task
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit tests for Task data model
 */
class TaskTest {
    @Test
    fun `task creation with default values`() {
        val task = Task(title = "Test", description = "Description")
        
        assertEquals("Test", task.title)
        assertEquals("Description", task.description)
        assertFalse(task.isCompleted)
        assertEquals(Priority.MEDIUM, task.priority)
    }
    
    @Test
    fun `task with high priority`() {
        val task = Task(
            title = "Urgent Task",
            description = "Important",
            priority = Priority.HIGH
        )
        
        assertEquals(Priority.HIGH, task.priority)
    }
    
    @Test
    fun `task completion toggle`() {
        val task = Task(title = "Test", description = "Desc", isCompleted = false)
        val completedTask = task.copy(isCompleted = true)
        
        assertTrue(completedTask.isCompleted)
    }
}

