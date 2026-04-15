<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Beauty Company</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>
    <header class="header container-fluid">
        <div class="row align-items-center">

            <div class="col-md-6 text-md-start text-center head">
                <h1>Beauty company</h1>
                <p><i>Beauty company is a <b>best beauty</b> products</i></p>
            </div>

            <div class="col-md-6 text-md-end text-center search">
                <input type="text" placeholder="Search products" class="form-control d-inline-block w-75">

            </div>

        </div>
<input type="checkbox" id="menu-toggle">

<label for="menu-toggle" class="hamburger">☰</label>
<nav class="navbar nav-menu justify-content-md-end justify-content-center mt-3">

    <a href="index.html">| Home |</a>
    <a href="aboutus.html">About Us |</a>
    <a href="pagination.html">Our Products |</a>
    <a href="contact.html">Contact Us |</a>
    <a href="${pageContext.request.contextPath}/register">Register Now |</a>
</nav>

    </header>

    <hr>

        <section class="container text-center my-5">
        <h1 style="font-size: 50px;">Welcome to Beauty Company</h1>
        <p style="font-size: 20px;">
            At Beauty Company, we believe that beauty is more than skin deep.
        </p>
         <a href="${pageContext.request.contextPath}/UserSignup">User Register Now </a>
    </section>

    <h1 class="text-center offer-title">Get upto 20% off on every product</h1>

    <hr>
    <section class="product-section container text-center">
        <h2>Our Products</h2>

        <div class="row g-4">

            <div class="col-lg-3 col-md-6">
                <div class="product-card">
                    <a href="foundation.html">
                        <img src="https://colorpluscosmetics.com/wp-content/uploads/2023/06/ColorPlus-Cosmetics-LA-Girl-Pro-Coverage-Foundation-GLM642-Fair-1-scaled-300x300.jpg"
                            alt="Foundation">
                    </a>
                    <p>Foundation</p>
                </div>
            </div>

            <div class="col-lg-3 col-md-6">
                <div class="product-card">
                    <a href="lipstick.html">
                        <img src="https://sdcdn.io/mac/us/mac_sku_M0N904_1x1_0.png?width=1440&height=1440"
                            alt="Lipstick">
                    </a>
                    <p>Lipstick</p>
                </div>
            </div>

            <div class="col-lg-3 col-md-6">
                <div class="product-card">
                    <a href="eyeliner.html">
                        <img src="https://img.drz.lazcdn.com/static/np/p/315b6e818ebe0a0e45c3ede9861cc2fe.jpg_720x720q80.jpg"
                            alt="Eyeliner">
                    </a>
                    <p>Eyeliner</p>
                </div>
            </div>

            <div class="col-lg-3 col-md-6">
                <div class="product-card">
                    <a href="mascara.html">
                        <img src="https://img.drz.lazcdn.com/static/np/p/6d47027e90ec8f5088c98415cbea7e18.jpg_720x720q80.jpg"
                            alt="Mascara">
                    </a>
                    <p>Mascara</p>
                </div>
            </div>

            <div class="col-lg-3 col-md-6">
                <div class="product-card">
                    <a href="blush.html">
                        <img src="https://www.narscosmetics.com/on/demandware.static/-/Sites-itemmaster_NARS/default/dw4ceb3107/2025/December/Blush/Soldiers/NARS_SP26_DeeplyBloomingCollection_PDPCrop_Blush_SoldierSwatch_NeverEnough_GLBL.jpg"
                            alt="Blush">
                    </a>
                    <p>Blush</p>
                </div>
            </div>

            <div class="col-lg-3 col-md-6 d-flex align-items-center">
                <a href="pagination.html" class="w-100">
                    <button type="submit" class="w-100">View All Products</button>
                </a>
            </div>

        </div>
    </section>

    <hr>
    <footer class="footer text-center">

        <p>Copyrights 2026 Beauty Company. All rights reserved.</p>
        <div class="social-icons">
            <a href="#"><img src="https://cdn-icons-png.flaticon.com/512/733/733547.png" alt="Facebook"></a>
            <a href="#"><img src="https://cdn-icons-png.flaticon.com/512/733/733579.png" alt="Twitter"></a>
            <a href="#"><img src="https://cdn-icons-png.flaticon.com/512/733/733558.png" alt="Instagram"></a>
            </div>
    </footer>

    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>
