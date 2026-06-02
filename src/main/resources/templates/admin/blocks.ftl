<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Адмін - Заблоковані рахунки</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<h1>Заблоковані рахунки</h1>

<section>
    <table border="1">
        <thead>
        <tr>
            <th>ID</th>
            <th>Номер рахунку</th>
            <th>Баланс</th>
            <th>Статус</th>
            <th>Дії</th>
        </tr>
        </thead>
        <tbody>
        <!-- Перебір усіх заблокованих рахунків -->
        <tr th:each="account : ${blockedAccounts}">
            <td th:text="${account.id}"></td>
            <td th:text="${account.accountNumber}"></td>
            <td th:text="${account.balance}"></td>
            <td th:text="${account.blocked ? 'Заблокований' : 'Активний'}"></td>
            <td>
                <!-- Кнопка розблокування -->
                <form th:action="@{/admin/unblock/{id}(id=${account.id})}" method="post">
                    <button type="submit">Розблокувати</button>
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
