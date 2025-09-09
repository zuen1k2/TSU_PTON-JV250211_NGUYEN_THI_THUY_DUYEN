package com.example.final_exam_task_manager.repository.imp;

import com.example.final_exam_task_manager.model.entity.Task;
import com.example.final_exam_task_manager.repository.TaskRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
@Transactional
public class TaskRepositoryImp implements TaskRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Task> findAll() {
        return entityManager.createQuery("from Task ", Task.class)
                .getResultList();
    }
    @Override
    public Task findById(int task_id) {
        return entityManager.createQuery("from Task  where task_id=: task_id",Task.class)
                .setParameter("task_id", task_id)
                .getSingleResult();
    }
    @Override
    public Task findByTaskName(String task_name) {
        return entityManager.createQuery("from Task where task_name =: task_name",Task.class)
                .setParameter("task_name", task_name)
                .getSingleResult();
    }
    @Override
    public boolean save(Task task) {
       try{
           entityManager.persist(task);
           return true;
       }catch (Exception e){
           e.printStackTrace();
           return false;
       }
    }
    @Override
    public boolean update(Task task) {
        try{
            entityManager.merge(task);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public boolean deleteById(int task_id) {
        try{
            Task task = findById(task_id);
            entityManager.remove(task);
            return true;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }


}
