package isim.ia2td3.tp3_2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val description: String,
    val coverImageRes: Int,
    val genre: String,
    val rating: Float,
    val price: String,
    val ownerPhoneNumber: String
) : Parcelable

