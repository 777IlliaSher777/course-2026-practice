<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Адмін - Користувачі</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h1>Список користувачів</h1>

<section>
    <table border="1">
        <thead>
        <tr>
            <th>ID</th>
            <th>Ім’я користувача</th>
            <th>Email</th>
            <th>Роль</th>
            <th>Дії</th>
        </tr>
        </thead>
        <tbody>
        <!-- Перебір усіх користувачів -->
        <tr th:each="user : ${users}">
            <td th:text="${user.id}"></td>
            <td th:text="${user.username}"></td>
            <td th:text="${user.email}"></td>
            <td th:text="${user.role}"></td>
            <td>
                <!-- Кнопка видалення -->
                <form th:action="@{/admin/users/delete/{id}(id=${user.id})}" method="post">
                    <button type="submit">Видалити</button>
                </form>
            </td>
        </tr>
        </tbody>
    </table>
</section>

<p>
    <a href="/admin/home">⬅ Повернутися на домашню сторінку адміністратора</a>
</p>
</body>
</html>
