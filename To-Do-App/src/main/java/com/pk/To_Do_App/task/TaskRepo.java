package com.pk.To_Do_App.task;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepo extends JpaRepository<TaskItem,Long> {
}
