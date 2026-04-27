<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Georgia', serif;
            background: #f4f1ec;
            min-height: 100vh;
            padding: 48px 24px;
        }
        .container { max-width: 1100px; margin: 0 auto; }

        /* Top bar */
        .top-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 12px;
            flex-wrap: wrap;
            gap: 16px;
        }
        .top-bar h1 { font-size: 2rem; color: #1a1a1a; letter-spacing: -0.5px; }
        .top-bar .actions { display: flex; gap: 12px; align-items: center; }

        .breadcrumb {
            font-size: 0.82rem;
            color: #999;
            margin-bottom: 32px;
        }
        .breadcrumb a { color: #666; text-decoration: none; }
        .breadcrumb a:hover { color: #1a1a1a; }
        .breadcrumb span { margin: 0 6px; }

        /* Buttons */
        .btn {
            padding: 10px 22px;
            border-radius: 3px;
            font-family: inherit;
            font-size: 0.9rem;
            cursor: pointer;
            border: 2px solid #1a1a1a;
            text-decoration: none;
            display: inline-block;
            transition: background 0.2s, color 0.2s;
        }
        .btn-primary { background: #1a1a1a; color: #f4f1ec; }
        .btn-primary:hover { background: #333; }
        .btn-outline { background: transparent; color: #1a1a1a; }
        .btn-outline:hover { background: #1a1a1a; color: #f4f1ec; }

        /* Count badge */
        .count-badge {
            background: #1a1a1a;
            color: #f4f1ec;
            font-size: 0.75rem;
            padding: 2px 8px;
            border-radius: 20px;
            margin-left: 8px;
            vertical-align: middle;
        }

        /* Empty state */
        .empty {
            text-align: center;
            padding: 100px 20px;
            color: #888;
        }
        .empty .empty-icon { font-size: 4rem; margin-bottom: 20px; }
        .empty p { font-size: 1.1rem; margin-bottom: 24px; }

        /* Product grid */
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 28px;
        }

        .product-card {
            background: #fff;
            border: 2px solid #1a1a1a;
            border-radius: 4px;
            overflow: hidden;
            display: flex;
            flex-direction: column;
            transition: transform 0.15s, box-shadow 0.15s;
        }
        .product-card:hover {
            transform: translateY(-3px);
            box-shadow: 4px 4px 0 #1a1a1a;
        }

        /* Image area */
        .product-img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            display: block;
            border-bottom: 2px solid #1a1a1a;
        }
        .no-image {
            width: 100%;
            height: 200px;
            background: #f0ede8;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 3.5rem;
            border-bottom: 2px solid #1a1a1a;
        }

        /* Card body */
        .card-body {
            padding: 20px;
            flex: 1;
            display: flex;
            flex-direction: column;
        }
        .product-name {
            font-size: 1.15rem;
            font-weight: bold;
            color: #1a1a1a;
            margin-bottom: 4px;
        }
        .product-title {
            font-size: 0.85rem;
            color: #888;
            font-style: italic;
            margin-bottom: 14px;
        }
        .product-price {
            font-size: 1.4rem;
            font-weight: bold;
            color: #1a1a1a;
            margin-bottom: 10px;
        }
        .product-notes {
            font-size: 0.82rem;
            color: #666;
            line-height: 1.6;
            flex: 1;
            margin-bottom: 18px;
        }

        /* Card footer */
        .card-footer {
            padding: 0 20px 20px;
        }
        .delete-btn {
            width: 100%;
            background: transparent;
            border: 1.5px solid #c0392b;
            color: #c0392b;
            padding: 9px 14px;
            border-radius: 3px;
            font-family: inherit;
            font-size: 0.85rem;
            cursor: pointer;
            transition: background 0.2s, color 0.2s;
        }
        .delete-btn:hover { background: #c0392b; color: #fff; }

        /* Toast notification */
        .toast {
            position: fixed;
            bottom: 24px;
            right: 24px;
            background: #1a1a1a;
            color: #f4f1ec;
            padding: 14px 22px;
            border-radius: 4px;
            font-size: 0.9rem;
            opacity: 0;
            transform: translateY(10px);
            transition: opacity 0.3s, transform 0.3s;
            z-index: 1000;
        }
        .toast.show { opacity: 1; transform: translateY(0); }
    </style>
</head>
<body>
    <div class="container">

        <div class="breadcrumb">
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <span>›</span>
            <strong>Products</strong>
        </div>

        <div class="top-bar">
            <h1>
                Products
                <span class="count-badge">${products.size()}</span>
            </h1>
            <div class="actions">
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/dashboard">← Dashboard</a>
                <a class="btn btn-primary" href="${pageContext.request.contextPath}/products/new">+ Add Product</a>
            </div>
        </div>

        <c:choose>
            <c:when test="${empty products}">
                <div class="empty">
                    <div class="empty-icon">📦</div>
                    <p>No products yet. Add your first one!</p>
                    <a class="btn btn-primary" href="${pageContext.request.contextPath}/products/new">Add Product</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="grid">
                    <c:forEach var="product" items="${products}">
                        <div class="product-card" id="card-${product.id}">
                            <c:choose>
                                <c:when test="${not empty product.imageUrl}">
                                    <img class="product-img"
                                         src="${product.imageUrl}"
                                         alt="${product.name}"
                                         onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
                                    <div class="no-image" style="display:none;">📦</div>
                                </c:when>
                                <c:otherwise>
                                    <div class="no-image">📦</div>
                                </c:otherwise>
                            </c:choose>

                            <div class="card-body">
                                <div class="product-name">${product.name}</div>
                                <div class="product-title">${product.title}</div>
                                <div class="product-price">$<c:out value="${product.price}"/></div>
                                <c:if test="${not empty product.notes}">
                                    <div class="product-notes">${product.notes}</div>
                                </c:if>
                            </div>

                            <div class="card-footer">
                                <button class="delete-btn" onclick="deleteProduct(${product.id}, '${product.name}')">
                                    Delete
                                </button>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="toast" id="toast"></div>

    <script>
        const contextPath = '${pageContext.request.contextPath}';

        function showToast(msg) {
            const t = document.getElementById('toast');
            t.textContent = msg;
            t.classList.add('show');
            setTimeout(() => t.classList.remove('show'), 2800);
        }

        async function deleteProduct(id, name) {
            if (!confirm('Delete "' + name + '"?')) return;
            try {
                const res = await fetch(contextPath + '/api/products/' + id, { method: 'DELETE' });
                const data = await res.json();
                if (data.status === 'success') {
                    const card = document.getElementById('card-' + id);
                    if (card) {
                        card.style.transition = 'opacity 0.3s';
                        card.style.opacity = '0';
                        setTimeout(() => card.remove(), 300);
                    }
                    showToast('"' + name + '" deleted.');
                } else {
                    alert('Failed: ' + (data.message || 'Unknown error'));
                }
            } catch (err) {
                alert('An error occurred. Please try again.');
            }
        }
    </script>
</body>
</html>
