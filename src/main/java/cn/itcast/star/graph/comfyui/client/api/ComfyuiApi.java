package cn.itcast.star.graph.comfyui.client.api;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiRequestDto;
import cn.itcast.star.graph.comfyui.client.pojo.DeleteQueueBody;
import cn.itcast.star.graph.comfyui.client.pojo.QueueTaskCount;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.HashMap;

public interface ComfyuiApi {

    @GET("/history")
    Call<HashMap> getHistoryTasks(@Query("max_items") int maxItems);


    @GET("/view")
    Call<ResponseBody> getView(@Query("filename") String filename, @Query("type") String type, @Query("subfolder") String subfolder);

    @GET("/object_info/{nodeName}")
    Call<HashMap> getNodeInfo(@Path("nodeName") String nodeName);

    /**
     * 取消当前的任务
     * @return
     */
    @GET("/interrupt")
    Call<HashMap> interruptTask();

    /**
     * 获取队列中的任务信息
     * @return
     */
    @GET("/queue")
    Call<HashMap> getQueueTasks();

    /**
     * 获取队列中的任务信息
     * @return
     */
    @POST("/queue")
    Call<HashMap> deleteQueueTasks(@Body DeleteQueueBody body);

    /**
     * 获取队列中任务数量
     * @return
     */
    @GET("/prompt")
    Call<QueueTaskCount> getQueueTaskCount();


    @POST("/prompt")
    Call<HashMap> addQueueTask(@Body ComfyuiRequestDto body);

    /**
     * 上传图片
     * @return
     */
    @Multipart
    @POST("/upload/image")
    Call<HashMap> uploadImage(@Part MultipartBody.Part image);

    /**
     * 上传图片
     * @return
     */
    @Multipart
    @POST("/upload/mask")
    Call<HashMap> uploadMask(@Part MultipartBody.Part image, @Part("type") RequestBody type, @Part("subfolder") RequestBody subfolder, @Part("original_ref") RequestBody originalRef);

    /**
     * 获取某个历史任务
     * @param promptId  任务ID
     * @return
     */
    @GET("/history/{promptId}")
    Call<HashMap> getHistoryTask(@Path("promptId") String promptId);


    @GET("/system_stats")
    Call<HashMap> getSystemStats();


}
