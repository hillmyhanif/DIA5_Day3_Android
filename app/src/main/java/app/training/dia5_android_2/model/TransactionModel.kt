package app.training.dia5_android_2.model

data class TransactionModel(
    val id: String,
    val amount: Double,
    val sender: String,
    val receiver: String,
    val status: String,
    val date: String,
    val type: String
)
