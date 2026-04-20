/**
 * Write a description of class SJFSchduler here.
 *
 * @author (Kowsar)
 */
import java.util.*;
public class SJFScheduler {
   public static List<Task> schedule(List<Task> tasks) {
       
       PriorityQueue<Task> tasksByDuration = new PriorityQueue<Task>(new Comparator<Task>() {
           
           public int compare(Task t1, Task t2) {
               int durationCompare= Integer.compare(t1.getDuration(),t2.getDuration());
               
               if(durationCompare!=0){
                   return durationCompare;
                }
               return Integer.compare(t1.getPriority(), t2.getPriority());
           }
       });
       tasksByDuration.addAll(tasks);
       
       List<Task> result = new ArrayList<>();
       while (!tasksByDuration.isEmpty()) {
           result.add(tasksByDuration.poll());
       }
       result.sort(new Comparator<Task>(){
           public int compare(Task t1, Task t2){
               int duration = Integer.compare(t1.getDuration(), t2.getDuration());
               if (duration !=0){
                   return duration;
               }
               return Integer.compare(t2.getPriority(), t1.getPriority());
           }
       });
       
       return result;
   }
}