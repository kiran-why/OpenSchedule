package org.example.rsreuwidget.ui

import android.view.View
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.widget.LinearLayout
import org.example.rsreuwidget.MainActivity
import org.example.rsreuwidget.settings.tr



internal fun MainActivity.render_qa() {
	val entries = listOf(
		tr(this, "How do I open a teacher or room schedule?", "Как открыть расписание преподавателя или аудитории?", "Comment voir l’emploi du temps d’un enseignant ou d’une salle ?") to tr(this,
			"Press and hold a class, then choose a teacher or room. These actions depend on the schedule data.",
			"Зажмите карточку пары и выберите преподавателя или аудиторию. Доступные действия зависят от данных расписания.",
			"Maintenez un cours appuyé, puis choisissez un enseignant ou une salle. Les actions dépendent des données disponibles."),
		tr(this, "Can I use a pet from another theme?", "Как выбрать питомца из другой темы?", "Comment choisir un compagnon d’un autre thème ?") to tr(this,
			"Enable pets in settings and choose any pet from the list. Theme default restores the original choice.",
			"В настройках включите «Показывать питомцев» и выберите любого питомца из списка. Пункт «По умолчанию» вернёт исходный выбор темы.",
			"Activez les compagnons dans les paramètres et choisissez-en un dans la liste. « Par défaut » rétablit le choix du thème."),
		tr(this, "Which widgets use theme frames?", "Где в виджетах видны рамки темы?", "Quels widgets affichent les cadres du thème ?") to tr(this,
			"In Lain, Atheism, Noctiflora and Kyouran, both widgets frame classes, Refresh and Tasks. “Outer widget frame” and “Outline widget class cards” work independently. The full schedule also frames the day controls.",
			"В Lain, Atheism, Noctiflora и Kyouran оба виджета обрамляют пары, обновление и задачи. «Внешняя рамка виджета» и «Обводка окон пар» включаются независимо. В полном расписании они также обрамляют стрелки и кнопку «Сегодня».",
			"Dans Lain, Atheism, Noctiflora et Kyouran, les deux widgets encadrent les cours et les boutons Actualiser et Tâches. « Cadre extérieur du widget » et « Contour des cartes de cours » se règlent séparément. Le grand widget encadre aussi les flèches et le bouton Aujourd’hui."),
		tr(this, "Schedule is missing", "Расписание не загрузилось", "Emploi du temps absent") to tr(this,
			"Check the university, faculty and group in Settings. Open Source to check whether the week is published, then Refresh. Cached weeks remain available offline.",
			"Проверьте университет, факультет и группу в настройках. Через меню действий откройте источник и проверьте, опубликована ли неделя. Затем обновите расписание. Загруженные ранее недели доступны без интернета.",
			"Vérifiez l’université, la faculté et le groupe. Vérifiez la publication de la semaine à la source, puis actualisez. Les semaines en cache restent accessibles hors ligne."),
		tr(this, "University services do not load with VPN", "Сервисы РГРТУ не загружаются с VPN", "Les services RSREU ne chargent pas avec le VPN") to tr(this,
			"Check whether the university site opens without VPN. If it does, open your VPN app (for example Happ on Android), find per-app proxy or split tunneling, select bypass mode and exclude OpenSchedule. Reconnect the VPN and refresh. OpenSchedule traffic will go outside the VPN. If it still fails, check the connection and university site. https://www.happ.su/main/dev-docs/app-management",
			"Проверьте, открывается ли сайт РГРТУ без VPN. Если да, откройте настройки VPN-клиента (например Happ на Android), найдите прокси по приложениям / раздельное туннелирование, выберите режим исключения (bypass) и добавьте OpenSchedule в список исключений. Переподключите VPN и обновите данные. Трафик OpenSchedule будет идти вне VPN. Если проблема осталась, проверьте интернет и доступность сайта университета. https://www.happ.su/main/ru/dev-docs/app-management",
			"Vérifiez le site universitaire sans VPN. S’il fonctionne, ouvrez les paramètres VPN (par exemple Happ sur Android), cherchez le proxy par application, choisissez le mode bypass et excluez OpenSchedule. Reconnectez le VPN et actualisez. Le trafic OpenSchedule passera hors du VPN. Vérifiez aussi Internet et le site universitaire."),
		tr(this, "University account and sign-in", "Вход в аккаунт РГРТУ", "Connexion au compte universitaire") to tr(this,
			"Use your university account in Journal or Library → actions → Account. Check credentials on the education portal if login fails. E-library access may require separate sign-in. Never send passwords in bug reports.",
			"Используйте аккаунт РГРТУ в журнале или в библиотеке через меню действий → Аккаунт. При ошибке проверьте логин и пароль на образовательном портале. Для ЭБС может потребоваться отдельный вход. Не присылайте пароли в отчётах об ошибках.",
			"Utilisez votre compte universitaire dans le journal ou dans Bibliothèque → actions → Compte. Vérifiez vos identifiants sur le portail. La bibliothèque électronique peut nécessiter une connexion distincte. Ne partagez pas vos mots de passe."),
		tr(this, "Widget is not updating", "Виджет не обновляется", "Le widget ne s’actualise pas") to tr(this,
			"Open OpenSchedule and refresh the schedule. Check Android battery and background restrictions. If needed, remove and add the widget again.",
			"Откройте OpenSchedule и обновите расписание. Проверьте ограничения батареи и фоновой работы в Android. При необходимости удалите и добавьте виджет снова.",
			"Ouvrez OpenSchedule et actualisez. Vérifiez les restrictions de batterie et d’arrière-plan. Si nécessaire, retirez puis ajoutez le widget."),
		tr(this, "Where are university services?", "Где журнал, библиотека и контакты?", "Où sont les services universitaires ?") to tr(this,
			"Enable the desired sections in Settings → Interface → Navigation and menu, then open the main menu.",
			"Включите нужные разделы в настройках интерфейса → Навигация и меню. Они появятся в главном меню.",
			"Activez les rubriques souhaitées dans Paramètres → Interface → Navigation et menu, puis ouvrez le menu principal."),
		tr(this, "How do I find free rooms?", "Как найти свободные аудитории?", "Comment trouver les salles libres ?") to tr(this,
			"Open Rooms, choose Find free rooms, then the building, floor and time. Rooms with unknown schedules are not counted as free.",
			"Откройте аудитории, выберите поиск свободных аудиторий, корпус, этаж и время. Аудитории с неизвестным расписанием не считаются свободными.",
			"Ouvrez Salles, choisissez les salles libres, le bâtiment, l’étage et l’heure. Les horaires inconnus ne sont pas considérés libres."),
		tr(this, "App icon did not change", "Значок приложения не изменился", "L’icône de l’application n’a pas changé") to tr(this,
			"Some launchers cache app icons or do not support pinned shortcuts. Check the app drawer and use the shortcut option if available.",
			"Некоторые лаунчеры кешируют значки или не поддерживают закреплённые ярлыки. Проверьте список приложений или используйте создание ярлыка, если оно доступно.",
			"Certains lanceurs gardent les icônes en cache ou ne prennent pas en charge les raccourcis épinglés. Vérifiez la liste des applications."),
		tr(this, "How do I restore the default look?", "Как вернуть стандартное оформление?", "Comment rétablir l’apparence ?") to tr(this,
			"Settings → Interface → Theme and appearance → Reset to defaults restores Shhware without deleting your data.",
			"Настройки → Интерфейс → Тема и оформление → Сбросить оформление. Вернётся Shhware; личные данные сохранятся.",
			"Paramètres → Interface → Thème et apparence → Rétablir les réglages d’apparence restaure Shhware sans supprimer les données.")
	)
	for ((question, answer) in entries) {
		val body = text(answer, 14f, muted).apply {
			visibility = View.GONE
			setPadding(dp(2), 0, dp(2), dp(4))
			if (Linkify.addLinks(this, Linkify.WEB_URLS)) {
				movementMethod = LinkMovementMethod.getInstance()
				setLinkTextColor(palette.accent)
			}
		}
		lateinit var heading: android.widget.TextView
		heading = browse_field("$question  ${collapse_marker(this, false)}") {
			val expanded = body.visibility != View.VISIBLE
			body.visibility = if (expanded) View.VISIBLE else View.GONE
			heading.text = action_label("$question  ${collapse_marker(this, expanded)}")
		}
		if (palette.artwork == null) heading.setPadding(dp(2), dp(2), dp(2), dp(2))
		heading.includeFontPadding = false
		content.addView(heading, LinearLayout.LayoutParams(-1, -2))
		content.addView(body, LinearLayout.LayoutParams(-1, -2))
		content.addView(View(this).apply { setBackgroundColor(border) }, LinearLayout.LayoutParams(-1, dp(1).coerceAtLeast(1)))
	}
	content.addView(command(tr(this, "Diagnostics", "Диагностика", "Diagnostic")) { show_diagnostics() })
}
