package com.leonai.mobile.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.*
import okio.ByteString
import java.util.concurrent.TimeUnit

class LeonBackendService : Service() {
    
    private var webSocket: WebSocket? = null
    private var client: OkHttpClient? = null
    
    companion object {
        private const val TAG = "LeonBackendService"
        private const val DEFAULT_SERVER_URL = "ws://localhost:1337/ws"
    }
    
    override fun onCreate() {
        super.onCreate()
        initializeWebSocket()
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    private fun initializeWebSocket() {
        client = OkHttpClient.Builder()
            .readTimeout(0, TimeUnit.MILLISECONDS)
            .build()
        
        val request = Request.Builder()
            .url(DEFAULT_SERVER_URL)
            .build()
        
        webSocket = client?.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                Log.d(TAG, "WebSocket connected")
            }
            
            override fun onMessage(webSocket: WebSocket, text: String) {
                Log.d(TAG, "Received message: $text")
                handleMessage(text)
            }
            
            override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
                Log.d(TAG, "Received bytes: ${bytes.hex()}")
            }
            
            override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                Log.d(TAG, "WebSocket closing: $code $reason")
            }
            
            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                Log.d(TAG, "WebSocket closed: $code $reason")
            }
            
            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                Log.e(TAG, "WebSocket error", t)
            }
        })
    }
    
    private fun handleMessage(message: String) {
        // Handle incoming messages from Leon backend
        // This would typically parse the message and update the UI
    }
    
    fun sendMessage(message: String) {
        webSocket?.send(message)
    }
    
    fun connectToServer(url: String) {
        // Reconnect to a different server
        webSocket?.close(1000, "Reconnecting")
        
        val request = Request.Builder()
            .url(url)
            .build()
        
        webSocket = client?.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                Log.d(TAG, "Connected to new server: $url")
            }
            
            override fun onMessage(webSocket: WebSocket, text: String) {
                handleMessage(text)
            }
            
            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                Log.e(TAG, "Failed to connect to server: $url", t)
            }
        })
    }
    
    override fun onDestroy() {
        super.onDestroy()
        webSocket?.close(1000, "Service destroyed")
        client?.dispatcher?.executorService?.shutdown()
    }
}