package com.katza.yoadfirebase1;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class GeminiActivity extends AppCompatActivity {

    private static final String TAG = "GeminiApiDebug";
    private static final String MODEL_NAME = "gemini-4-hydrogen"; //"gemini-flash-latest";

    private EditText etQuestion;
    private Button btnSend;
    private TextView tvAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gemini);

        etQuestion = findViewById(R.id.etQuestion);
        btnSend = findViewById(R.id.btnSend);
        tvAnswer = findViewById(R.id.tvAnswer);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String question = etQuestion.getText().toString().trim();
                if (question.isEmpty()) {
                    Toast.makeText(GeminiActivity.this, "אנא הקלד שאלה", Toast.LENGTH_SHORT).show();
                    return;
                }
                tvAnswer.setText("חושב...");
                btnSend.setEnabled(false);
                sendQuestionToGemini(question);
            }
        });
    }

    private void sendQuestionToGemini(String question) {
        sendQuestionWithRetry(question, 0);
    }

    private void sendQuestionWithRetry(String question, int attempt) {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
                .build();

        GeminiRequest geminiRequest = new GeminiRequest(question);
        Gson gson = new Gson();
        String json = gson.toJson(geminiRequest);

        MediaType jsonType = MediaType.get("application/json; charset=utf-8");
        RequestBody body = RequestBody.create(json, jsonType);

        String url = "https://generativelanguage.googleapis.com/v1beta/models/" + MODEL_NAME + ":generateContent";
        Request request = new Request.Builder()
                .url(url)
                .addHeader("x-goog-api-key", BuildConfig.GEMINI_API_KEY)
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e(TAG, "Network request failed: " + e.getMessage());
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        btnSend.setEnabled(true);
                        tvAnswer.setText("שגיאת תקשורת: " + e.getMessage());
                    }
                });
            }

            @Override
            public void onResponse(Call call, Response response) {
                try (Response res = response) {
                    if (res.isSuccessful() && res.body() != null) {
                        String jsonResponse = res.body().string();
                        Log.d(TAG, "Response JSON: " + jsonResponse);
                        GeminiResponse geminiResponse = gson.fromJson(jsonResponse, GeminiResponse.class);
                        
                        final String answer;
                        if (geminiResponse != null) {
                            answer = geminiResponse.getAnswer();
                        } else {
                            answer = "שגיאה בפענוח תשובת השרת";
                        }

                        runOnUiThread(() -> {
                            btnSend.setEnabled(true);
                            tvAnswer.setText(answer);
                        });
                    } else {
                        final int statusCode = res.code();
                        String errorBody = "";
                        if (res.body() != null) {
                            errorBody = res.body().string();
                        }
                        Log.e(TAG, "Server error (" + statusCode + "): " + errorBody);

                        // אם השרת עמוס (503) וניסינו פחות מ-3 פעמים, ננסה שוב אחרי 2 שניות
                        if (statusCode == 503 && attempt < 3) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    tvAnswer.setText("השרת עמוס, מנסה שוב (" + (attempt + 1) + "/3)...");
                                }
                            });
                            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(
                                    new Runnable() {
                                        @Override
                                        public void run() {
                                            sendQuestionWithRetry(question, attempt + 1);
                                        }
                                    },
                                    2000
                            );
                        } else {
                            final String displayError;
                            if (errorBody.isEmpty()) {
                                displayError = "שגיאה מהשרת (קוד " + statusCode + ")";
                            } else {
                                displayError = "שגיאה מהשרת (קוד " + statusCode + "): " + errorBody;
                            }
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    btnSend.setEnabled(true);
                                    tvAnswer.setText(displayError);
                                }
                            });
                        }
                    }
                } catch (Throwable t) {
                    Log.e(TAG, "Exception processing response", t);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            btnSend.setEnabled(true);
                            tvAnswer.setText("שגיאה בעת עיבוד התשובה: " + t.getMessage());
                        }
                    });
                }
            }
        });
    }
}