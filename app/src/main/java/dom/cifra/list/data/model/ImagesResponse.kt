package dom.cifra.list.data.model

import com.google.gson.annotations.SerializedName

data class ImagesResponse(
    @SerializedName("message") val images: List<String>?,
    @SerializedName("status") val status: String
)
