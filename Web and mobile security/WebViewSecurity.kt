// WebView в Android может загружать веб-контент
// Если приложение рендерит пользовательские данные без экранирования:
 
// ❌ Опасно: XSS в WebView может получить доступ к Android-bridge
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(myAndroidBridge, "Android")
// Если контент загружается из ненадежного источника - JS сможет вызвать
// методы Android.doSomethingPrivileged()
 
// ✅ Правильно: JavascriptInterface только для доверенных источников
// + ContentSecurityPolicy на загружаемых страницах
// + явное HTML-экранирование пользовательских данных перед loadData()
 
fun String.escapeHtml(): String = this
	.replace("&", "&amp;")
	.replace("<", "&lt;")
	.replace(">", "&gt;")
	.replace("\"", "&quot;")
	.replace("'", "&#39;")
 
val safeHtml = "<html><body><p>${userInput.escapeHtml()}</p></body></html>"
webView.loadData(safeHtml, "text/html", "UTF-8")
 
// Если нужно просто показать текст - TextView предпочтительнее WebView:
// textView.text = userInput  // никакого HTML-парсинга, никаких рисков
