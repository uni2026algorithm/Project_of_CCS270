
/**
 * Write a description of class MiltiCriteriaScheduler here.
 *
 * @author (Kowsar)
 */
import java.util.*;
public class MultiCriteriaScheduler
{
    public static List<Task> schedule(List<Task> tasks) {
        
       PriorityQueue<Task> tasksByCriteria = new PriorityQueue<Task>(new Comparator<Task>() {
           
           public int compare(Task t1, Task t2) {
               
               int deadlineCompare = t1.getDeadline().compareTo(t2.getDeadline());
               if(deadlineCompare!= 0){
                   return deadlineCompare;
                }
               
               int durationCompare= Integer.compare(t1.getDuration(),t2.getDuration());
               if(durationCompare!= 0){
                   return durationCompare;
                }
                
               int priorityCompare= Integer.compare(t2.getPriority(), t1.getPriority());
               if(priorityCompare!= 0){
                   return priorityCompare;
                }
                
               return t1.getName().compareTo(t2.getName());
           }
       });
       tasksByCriteria.addAll(tasks);
       
       List<Task> result = new ArrayList<>();
       while (!tasksByCriteria.isEmpty()) {
           result.add(tasksByCriteria.poll());
       }
       
       result.sort(new Comparator<Task>(){
           public int compare(Task t1, Task t2){
               int deadline = t1.getDeadline().compareTo(t2.getDeadline());
               if (deadline !=0){
                   return deadline;
               }
               
               int duration = Integer.compare(t1.getDuration(), t2.getDuration());
               if (duration !=0){
                   return duration;
                }
            
                int priority = Integer.compare(t2.getPriority(), t1.getPriority());
               if(priority !=0){
                   return priority;
                }
                return t1.getName().compareTo(t2.getName());
           }
       });
       
       return result;
   }
}