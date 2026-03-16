<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Beauty Company</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        *{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{
    font-family:'Poppins', Arial, sans-serif;
    background:linear-gradient(180deg,#f9fbe7,#ffffff);
    color:#333;
}

.header{
    background:linear-gradient(135deg,#e8f5e9,#c8e6c9);
    padding:25px 50px;
    box-shadow:0 4px 15px rgba(0,0,0,0.08);
}

.head h1{
    font-size:60px;
    color:#1b5e20;
}

.head p{
    font-size:18px;
    color:#2e7d32;
}

.search input{
    border-radius:30px;
    padding:10px;
    border:1px solid #c8e6c9;
}



.navbar{
    gap:10px;
}

.navbar a{
    text-decoration:none;
    font-weight:600;
    color:#2e7d32;
    padding:6px 10px;
    border-radius:6px;
    transition:0.3s;
    font-size: 25px;
    align-items: center;
}

.navbar a:hover{
    background:#2e7d32;
    color:white;
}


.product-section{
    padding:50px 0;
}



.product-card{
    background:white;
    padding:20px;
    border-radius:18px;
    box-shadow:0 10px 25px rgba(0,0,0,0.08);
    height:100%;
    display:flex;
    flex-direction:column;
    justify-content:space-between;
    transition:0.3s;
}

.product-card:hover{
    transform:translateY(-6px);
    box-shadow:0 18px 40px rgba(0,0,0,0.15);
}
.product-card img{
    max-height:220px;
    width:auto;
    max-width:100%;
    margin:auto;
    display:block;
    object-fit:contain;
    margin-bottom:15px;
}

.product-card p{
    font-weight:600;
    color:#2e7d32;
}


button{
    padding:12px;
    border-radius:25px;
    border:none;
    background:#2e7d32;
    color:white;
    font-weight:600;
    transition:0.3s;
}

button:hover{
    background:#1b5e20;
}

.footer{
    background:linear-gradient(135deg,#e8f5e9,#c8e6c9);
    padding:20px;
    margin-top:60px;
    color:#1b5e20;
}

.social-icons img{
    height:24px;
    margin:10px;
}

#menu-toggle{
    display:none;
}

.hamburger{
    display:none;
    font-size:28px;
    cursor:pointer;
    color:#2e7d32;
}

@media(max-width:768px){

    .header{
        padding:20px;
    }

    .head h1{
        font-size:32px;
    }

    .head p{
        font-size:14px;
    }

    .search input{
        font-size:14px;
    }

    .nav-menu{
        display:none;
        flex-direction:column;
        background:white;
        position:absolute;
        right:20px;
        top:120px;
        padding:15px;
        border-radius:10px;
        box-shadow:0 5px 20px rgba(0,0,0,0.2);
    }

    #menu-toggle:checked + .hamburger + .nav-menu{
        display:flex;
    }

    .hamburger{
        display:block;
        margin:auto;
    }

    .navbar a{
        font-size:15px;
        padding:8px;
    }

    .offer-title{
        font-size:20px;
    }

    .product-card img{
        max-height:170px;
    }

}
    </style>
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
</nav>

    </header>

    <hr>

        <section class="container text-center my-5">
        <h1 style="font-size: 50px;">Welcome to Beauty Company</h1>
        <p style="font-size: 20px;">
            At Beauty Company, we believe that beauty is more than skin deep.
        </p>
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
