package com.pipe.avi.network;

import com.pipe.avi.controller.model.AnswerRequest;
import com.pipe.avi.controller.model.NextQuestionRequest;
import com.pipe.avi.controller.model.QuestionResponse;
import com.pipe.avi.controller.model.UpdateScoreResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface RiasecApi {

    @POST("next-question")
    Call<QuestionResponse> getNextQuestion(@Body NextQuestionRequest request);

    @POST("answer") // 🔥 CORREGIDO
    Call<UpdateScoreResponse> updateScore(@Body AnswerRequest request);

}
