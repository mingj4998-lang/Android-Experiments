package com.example.myapplication20250917.exp_5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.okhttp.OkHttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.ui.PlayerView;

import com.bumptech.glide.Glide;
import com.example.myapplication20250917.R;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class WebActivity extends AppCompatActivity {
    //流媒体拉取交给OkHttp库
    //OkHttp enqueue管理线程
    private final OkHttpClient client = new OkHttpClient.Builder().build();

    Button button1,button2,button3,button4,button5,button6;
    TextView textView1,textView2;
    String textUrl="https://catfact.ninja/fact";
    ImageView imageView1,imageView2;
    String imageUrl="https://www.httpbin.org/image/png";
    VideoView videoView1;
    PlayerView playerView;
    ExoPlayer player=null;
    String streamUrl="https://www.w3schools.com/html/movie.mp4";
    boolean hasSetSource=false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1=findViewById(R.id.webbutton1);
        button2=findViewById(R.id.webbutton2);
        button3=findViewById(R.id.webbutton3);
        button4=findViewById(R.id.webbutton4);
        button5=findViewById(R.id.webbutton5);
        button6=findViewById(R.id.webbutton6);
        textView1=findViewById(R.id.webtextView1);
        textView2=findViewById(R.id.webtextView2);
        imageView1=findViewById(R.id.imageView1);
        imageView2=findViewById(R.id.imageView2);
        videoView1=findViewById(R.id.videoView1);
        playerView=findViewById(R.id.playerView);
        Context context=this;

        //原生方式实现网页文字请求
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        String result= null;
                        try {
                            result = fetchWithHtpURLConnection(textUrl);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        String finalResult = result;
                        //在主线程更新UI
                        String finalResult1 = result;
                        runOnUiThread(()->{
                            try {
                                Gson gson=new Gson();
                                CatFact data=gson.fromJson(finalResult1,CatFact.class);
                                textView1.setText(data.fact);
                            } catch (JsonSyntaxException e) {
                                textView1.setText("请求失败");
                            }
                        });
                    }

                    private String fetchWithHtpURLConnection(String string) throws IOException {
                        //建立连接
                        URL url=new URL(string);
                        HttpURLConnection connection=(HttpURLConnection) url.openConnection();

                        //配置请求方式和超时
                        connection.setRequestMethod("GET");
                        connection.setConnectTimeout(15000);//连接超时15s
                        connection.setReadTimeout(10000);   //读取超时10s

                        //获取响应码并判断
                        int responseCode=connection.getResponseCode();
                        InputStream inputStream;
                        if(responseCode==HttpURLConnection.HTTP_OK){
                            inputStream=connection.getInputStream();
                        }else {
                            inputStream=connection.getErrorStream();
                        }

                        //解析响应
                        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));
                        StringBuilder response=new StringBuilder();
                        String line;
                        while ((line=reader.readLine())!=null){
                            response.append(line);
                        }
                        return  response.toString();
                    }
                }).start();
            }
        });

        //OkHttp库实现网页文字请求
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Request request=new Request.Builder()
                        .url(textUrl)
                        .build();

                client.newCall(request).enqueue(new okhttp3.Callback(){

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        ResponseBody body=response.body();
                        if(body==null) return;
                        String result=body.string();
                        runOnUiThread(()->{
                                    Gson gson=new Gson();
                                    CatFact data=gson.fromJson(result, CatFact.class);
                                    textView2.setText(data.fact);
                                });

                    }

                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        runOnUiThread(()->textView2.setText("请求失败"));
                    }
                });
            }
        });


        //原生方式实现图片请求
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        Bitmap bitmap=downloadImage(imageUrl);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Drawable oldDrawable=imageView1.getDrawable();
                                if(oldDrawable instanceof BitmapDrawable){
                                    Bitmap oldBitmap=((BitmapDrawable)oldDrawable).getBitmap();
                                    if(oldBitmap!=null&&!oldBitmap.isRecycled()){
                                        oldBitmap.recycle();//回收Bitmap
                                    }
                                }
                                BitmapDrawable drawable=new BitmapDrawable(getResources(),bitmap);
                                imageView1.setImageDrawable(drawable);
                            }
                        });
                    }
                }).start();

            }
        });

        //Glide库实现图片请求
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Glide.with(context)
                        .load(imageUrl)
                        .into(imageView2);
            }
        });

        // 避免videoView被 CardView 背景影响
        videoView1.setZOrderOnTop(true);
        videoView1.setZOrderMediaOverlay(true);
        videoView1.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        videoView1.setOnPreparedListener(mp -> {
            // 准备好以后再播，避免黑屏/卡住
            videoView1.start();
            button5.setText("暂停");
        });

//        videoView1.setOnErrorListener((mp, what, extra) -> {
//            Log.e("VideoView", "error what=" + what + " extra=" + extra);
//            Toast.makeText(this, "VideoView 播放失败：" + what + "/" + extra, Toast.LENGTH_SHORT).show();
//            hasSetSource = false;
//            button5.setText("原生 VideoView 播放");
//            return true; // 表示错误已处理
//        });


        //原生方式实现流媒体请求
        button5.setOnClickListener(v -> {
            if (!hasSetSource) {//第一次点击需进行URL解析
                hasSetSource = true;
                videoView1.setVideoURI(Uri.parse(streamUrl));
                return;
            }
            if (videoView1.isPlaying()) {
                videoView1.pause();
                button5.setText("播放");
            } else {
                videoView1.start();
                button5.setText("暂停");
            }
        });



        //ExoPlayer+OkHttpDataSource实现流媒体请求
        button6.setOnClickListener(v-> {
            if(player==null) return;
            if(player.isPlaying()){
                player.pause();
                button6.setText("播放");
            }else {
                player.play();
                button6.setText("暂停");
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        initPlayer();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (player != null) {
            player.release();
            player = null;
        }
    }

    //创建+配置+prepare
    @OptIn(markerClass = UnstableApi.class) private void initPlayer() {
        //媒体源工厂解析网络数据源与媒体格式
        OkHttpDataSource.Factory dataSourceFactory=new OkHttpDataSource.Factory(client);
        DefaultMediaSourceFactory mediaSourceFactory=new DefaultMediaSourceFactory(dataSourceFactory);
        //播放器
         player=new ExoPlayer.Builder(this)
                 .setMediaSourceFactory(mediaSourceFactory)
                .build();

         //UI绑定
        playerView.setPlayer(player);

        //媒体资源设置
        try {

            //source
            MediaItem mediaItem=MediaItem.fromUri(streamUrl);
            player.setMediaItem(mediaItem);

            //Error Example
            //java.lang.IllegalStateException: ``No suitable media source`` factory found for content type: 2

        } catch (Exception e) {
            Log.e("DEBUG", String.valueOf(e));
        }

        player.prepare();
        //初始不播，等按钮
        player.setPlayWhenReady(false);

    }


    private Bitmap downloadImage(String path){
        HttpURLConnection connection = null;
        InputStream inputStream = null;

        try {
            URL url = new URL(path);
            connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();

            inputStream = connection.getInputStream();
            return BitmapFactory.decodeStream(inputStream);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            try {
                if (inputStream != null) inputStream.close();
            } catch (Exception ignored) {}

            if (connection != null) connection.disconnect();
        }
    }

}

