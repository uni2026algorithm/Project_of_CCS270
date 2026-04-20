
/**
 * Write a description of class EDFScheduler here.
 *
 * @author (Kowsar)
 */
import java.util.*;
public class EDFScheduler
{
   public static List<Task> schedule(List<Task> tasks){
     PriorityQueue<Task> taskByDeadline = new PriorityQueue<Task>(new Comparator<Task>(){ 
         public int compare(Task t1, Task t2){
          return t1.getDeadline().compareTo(t2.getDeadline());
        }
    }); 
    taskByDeadline.addAll(tasks);
    
    List<Task> result= new ArrayList<>();
    
    while(!taskByDeadline.isEmpty()){
        result.add(taskByDeadline.poll());
    }
    
    result.sort(new Comparator<Task>(){
        public int compare(Task t1, Task t2){
            return t1.getDeadline().compareTo(t2.getDeadline());
        }
    });
    
    return result;
    }
}