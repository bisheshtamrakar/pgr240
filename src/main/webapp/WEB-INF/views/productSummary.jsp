<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Product Summary</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Georgia', serif;
            background: #f4f1ec;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 40px 20px;
        }
        .card {
            background: #fff;
            border: 2px solid #1a1a1a;
            border-radius: 4px;
            width: 100%;
            max-width: 520px;
            overflow: hidden;
        }
        .card-header {
            background: #1a1a1a;
            color: #f4f1ec;
            padding: 24px 32px;
        }
        .card-header .label {
            font-size: 0.75rem;
            letter-spacing: 2px;
            text-transform: uppercase;
            opacity: 0.6;
            margin-bottom: 6px;
        }
        .card-header h1 { font-size: 1.5rem; letter-spacing: -0.5px; }
        .product-image {
            width: 100%;
            height: 220px;
            object-fit: cover;
            display: block;
            border-bottom: 2px solid #1a1a1a;
        }
        .no-image {
            width: 100%;
            height: 120px;
            background: #f0ede8;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 3rem;
            border-bottom: 2px solid #1a1a1a;
        }
        .details { padding: 28px 32px; }
        .detail-row {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            padding: 14px 0;
            border-bottom: 1px solid #eee;
        }
        .detail-row:last-child { border-bottom: none; }
        .detail-label {
            font-size: 0.75rem;
            letter-spacing: 1px;
            text-transform: uppercase;
            color: #888;
            font-weight: bold;
            min-width: 100px;
        }
        .detail-value {
            font-size: 0.95rem;
            color: #1a1a1a;
            text-align: right;
            flex: 1;
            margin-left: 16px;
        }
        .price-value {
            font-size: 1.3rem;
            font-weight: bold;
            color: #1a1a1a;
        }
        .notes-value {
            font-size: 0.88rem;
            color: #555;
            line-height: 1.6;
            text-align: right;
        }
        .actions {
            padding: 0 32px 32px;
            display: flex;
            gap: 12px;
        }
        .btn {
            flex: 1;
            padding: 13px;
            border-radius: 3px;
            font-family: inherit;
            font-size: 0.95rem;
            cursor: pointer;
            border: 2px solid #1a1a1a;
            transition: background 0.2s, color 0.2s;
            text-align: center;
            text-decoration: none;
            display: block;
        }
        .btn-primary { background: #1a1a1a; color: #f4f1ec; }
        .btn-primary:hover { background: #333; }
        .btn-outline { background: transparent; color: #1a1a1a; }
        .btn-outline:hover { background: #1a1a1a; color: #f4f1ec; }
        .success-msg {
            margin: 0 32px 16px;
            background: #eafaf1;
            border: 1px solid #2ecc71;
            color: #1a7a4a;
            padding: 10px 14px;
            border-radius: 3px;
            font-size: 0.88rem;
            display: none;
        }
    </style>
</head>
<body>
    <div class="card">
        <div class="card-header">
            <div class="label">Review before adding</div>
            <h1>Product Summary</h1>
        </div>

        <!-- Image -->
        <c:choose>
            <c:when test="${not empty imageUrl}">
                <img class="product-image" src="${imageUrl}" alt="${name}"
                     onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
                <div class="no-image" style="display:none;">📦</div>
            </c:when>
            <c:otherwise>
                <div class="no-image">📦</div>
            </c:otherwise>
        </c:choose>

        <div class="details">
            <div class="detail-row">
                <span class="detail-label">Name</span>
                <span class="detail-value">${name}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Title</span>
                <span class="detail-value">${title}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Price</span>
                <span class="detail-value price-value">$${price}</span>
            </div>
            <c:if test="${not empty notes}">
                <div class="detail-row">
                    <span class="detail-label">Notes</span>
                    <span class="detail-value notes-value">${notes}</span>
                </div>
            </c:if>
        </div>

        <div class="success-msg" id="successMsg">✓ Product added successfully! Redirecting...</div>

        <div class="actions">
            <a class="btn btn-outline" href="${pageContext.request.contextPath}/products/new">← Edit</a>
            <button class="btn btn-primary" id="confirmBtn" onclick="confirmAdd()">Confirm & Add</button>
        </div>
    </div>

    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <script>
        const contextPath = '${pageContext.request.contextPath}';

        async function confirmAdd() {
            const btn = document.getElementById('confirmBtn');
            btn.disabled = true;
            btn.textContent = 'Adding...';

            try {
                const res = await fetch(contextPath + '/api/products', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({
                        name:     '${name}',
                        title:    '${title}',
                        price:    parseFloat('${price}'),
                        imageUrl: '${imageUrl}',
                        notes:    '${notes}'
                    })
                });
                const data = await res.json();
                if (data.status === 'success') {
                    document.getElementById('successMsg').style.display = 'block';
                    setTimeout(() => {
                        window.location.href = contextPath + '/products';
                    }, 1200);
                } else {
                    alert('Error: ' + JSON.stringify(data.errors || data.message));
                    btn.disabled = false;
                    btn.textContent = 'Confirm & Add';
                }
            } catch (err) {
                alert('An error occurred. Please try again.');
                btn.disabled = false;
                btn.textContent = 'Confirm & Add';
            }
        }
    </script>
</body>
</html>
