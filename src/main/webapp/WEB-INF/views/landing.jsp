<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>FoodTracker — контроль рациона и калорий</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
  <style>
    .hero { text-align:center; padding:64px 16px; }
    .hero h1 { font-size: 2rem; margin: 0 0 8px; }
    .hero p  { color: #6b7280; margin: 0 auto 24px; max-width: 720px; line-height: 1.7; }
    .cta { display:flex; gap:12px; justify-content:center; flex-wrap:wrap; }
    .features {
      display:grid;
      grid-template-columns: repeat(auto-fit,minmax(240px,1fr));
      gap:24px;
      margin-top:40px;
    }
    .feature-card {
      padding:20px;
      border-radius:12px;
      background:#fff;
      box-shadow: 0 1px 3px rgba(0,0,0,.08);
      line-height: 1.6;
    }
    .feature-card h3 { margin-bottom: 6px; }
    .muted { color:#6b7280; }
    .container-narrow { max-width: 980px; margin: 0 auto; padding: 0 16px; }
    .footer { text-align:center; color:#9ca3af; font-size:.9rem; padding:24px 0; }
    body.landing { background: linear-gradient(180deg,#f8fafc 0%, #ffffff 100%); }
    .brand { font-weight: 700; }
  </style>
</head>
<body class="landing">
<header class="topbar">
  <div class="container">
    <a class="brand" href="${pageContext.request.contextPath}/">FoodTracker</a>
    <nav class="nav">
      <a href="${pageContext.request.contextPath}/auth/login">Войти</a>
      <a class="btn btn-primary" href="${pageContext.request.contextPath}/auth/register">Зарегистрироваться</a>
    </nav>
  </div>
</header>

<main>
  <section class="hero">
    <div class="container-narrow">
      <h1>Личный трекер питания и БЖУ</h1>
      <p>
        FoodTracker помогает рассчитать суточную норму по формуле Mifflin–St Jeor, вести дневник питания,
        создавать свою базу продуктов и рецептов, а также анализировать калории и БЖУ за день.
      </p>
      <div class="cta">
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/auth/register">Начать бесплатно</a>
        <a class="btn" href="${pageContext.request.contextPath}/auth/login">У меня уже есть аккаунт</a>
      </div>

      <div class="features">
        <div class="feature-card">
          <h3>Расчёт суточной нормы</h3>
          <p class="muted">Автоподстановка параметров на дашборде, расчёт калорий и БЖУ с учётом активности.</p>
        </div>
        <div class="feature-card">
          <h3>Дневник питания</h3>
          <p class="muted">Быстро добавляйте приёмы пищи и контролируйте итоги дня по калориям, белкам, жирам и углеводам.</p>
        </div>
        <div class="feature-card">
          <h3>Своя база продуктов и рецептов</h3>
          <p class="muted">Создавайте продукты и рецепты, отмечайте публичность и переиспользуйте ингредиенты.</p>
        </div>
        <div class="feature-card">
          <h3>Безопасность и роли</h3>
          <p class="muted">Аутентификация, авторизация, CSRF-защита и административные инструменты.</p>
        </div>
      </div>
    </div>
  </section>
</main>

<footer class="footer">
  © <script>document.write(new Date().getFullYear())</script> FoodTracker
</footer>

<script src="${pageContext.request.contextPath}/assets/app.js"></script>
</body>
</html>
