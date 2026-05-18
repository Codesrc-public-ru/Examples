import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
 
fun createSecureStorage(context: Context): SharedPreferences {
	val masterKey = MasterKey.Builder(context)
    	.setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
    	// Ключ генерируется в Android Keystore, никогда не покидает TEE
    	.build()
	
    return EncryptedSharedPreferences.create(
    	context,
    	"secure_prefs",
    	masterKey,
    	EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
    	EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
	)
}
 
// Использование
val securePrefs = createSecureStorage(context)
securePrefs.edit().putString("auth_token", token).apply()
// Файл на диске зашифрован, ключ в аппаратном хранилище
