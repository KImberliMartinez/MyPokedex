package martinez.kimberlil.mypokedex.storage

import android.content.Context
import android.net.Uri
import android.util.Log
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback

class ImageCloud {
    private val CLOUD_NAME= "deoqbjysb"
    private val UPLOAD_PRESET="pokemon-upload"

    fun initCloudinary(context: Context){
        val config: MutableMap<String,String> = HashMap()
        config ["cloud_name"]=CLOUD_NAME
        MediaManager.init(context,config)
    }

    fun uploadImage(imageUri: Uri):String{
        var url=""
        MediaManager.get().upload(imageUri).unsigned(UPLOAD_PRESET).callback(object: UploadCallback{
            override fun onStart(requestId: String?) {
                Log.i("PHOTO","Se esta empezando la subida")
            }

            override fun onProgress(
                requestId: String?,
                bytes: Long,
                totalBytes: Long
            ) {
                Log.i("PHOTO","$bytes"+ "total:"+
                        "$totalBytes")
            }

            override fun onSuccess(
                requestId: String?,
                resultData: Map<*, *>?
            ) {
               url=(resultData?.get("secure_url")?:"")as String
            }

            override fun onError(
                requestId: String?,
                error: ErrorInfo?
            ) {
                error("No se pudo subir la imagen")
            }

            override fun onReschedule(
                requestId: String?,
                error: ErrorInfo?
            ) {
                Log.i("PHOTO","reschedule")

            }

        }).dispatch()
        return url
    }
}