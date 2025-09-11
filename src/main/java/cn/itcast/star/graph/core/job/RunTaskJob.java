package cn.itcast.star.graph.core.job;

import cn.itcast.star.graph.comfyui.client.api.ComfyuiApi;
import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.service.RedisService;
import cn.itcast.star.graph.core.service.UserFundRecordService;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RSemaphore;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.HashMap;

@Component
@Slf4j
public class RunTaskJob {

    @Autowired
    RedisService redisService;
    @Autowired
    ComfyuiApi comfyuiApi;
    @Autowired
    RedissonClient redissonClient;

    @Autowired
    UserFundRecordService userFundRecordService;

    public static final String SPRING_TASK_LOCK_KEY = "lock:task";


    public void addTaskToQueue(){
        try {
            ComfyuiTask comfyuiTask = redisService.popQueueTask();
            if (comfyuiTask==null){
                return;
            }
            Call<HashMap> addTask = comfyuiApi.addQueueTask(comfyuiTask.getComfyuiRequestDto());
            Response<HashMap> execute = addTask.execute();
            if (execute.isSuccessful()){
                HashMap body = execute.body();
                comfyuiTask.setPromptId(body.get("propmt_id").toString());
                log.info("添加任务到comfyui成功");
                redisService.addStartTask(comfyuiTask.getPromptId(),comfyuiTask);


            }else {
                String err = execute.errorBody().toString();
                RSemaphore semaphore = redissonClient.getSemaphore(TASK_RUN_SEMAPHORE);
                semaphore.release();
                log.error("添加任务到comfyui失败：{}",err);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    public final static String TASK_RUN_SEMAPHORE = "TASK_RUN_SEMAPHORE";

    @Scheduled(cron = "*/1 * * * * ?")
    public void task(){
        //获取分布式锁对象
        RLock lock = redissonClient.getLock(SPRING_TASK_LOCK_KEY);
        //尝试上锁
       if (lock.tryLock()){
           try {

               //获取信号量对象
               RSemaphore semaphore = redissonClient.getSemaphore(TASK_RUN_SEMAPHORE);
               if (redisService.hasQueueTask()){
                   if (semaphore.tryAcquire()){
                       System.out.println("推送到Comfyui开关开始");
                       addTaskToQueue();
                   }

               }
               //尝试获取一个信号量

           }
           finally {
               ComfyuiTask comfyuiTask = redisService.popQueueTask();
               if (comfyuiTask==null) return;
               userFundRecordService.freezeReturn(comfyuiTask.getUserId(),comfyuiTask.getSize());
               lock.unlock();
           }
       }

    }



}
