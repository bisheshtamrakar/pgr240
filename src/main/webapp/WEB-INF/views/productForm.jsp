<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Product</title>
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
            padding: 48px 40px;
            width: 100%;
            max-width: 520px;
        }
        .back { display: inline-block; margin-bottom: 24px; font-size: 0.85rem; color: #888; text-decoration: none; }
        .back:hover { color: #1a1a1a; }
        h1 { font-size: 1.8rem; color: #1a1a1a; margin-bottom: 32px; letter-spacing: -0.5px; }
        label {
            display: block;
            font-size: 0.8rem;
            font-weight: bold;
            letter-spacing: 1px;
            text-transform: uppercase;
            color: #444;
            margin-bottom: 6px;
            margin-top: 20px;
        }
        input[type="text"], input[type="number"], textarea {
            width: 100%;
            padding: 12px 14px;
            border: 1.5px solid #ccc;
            border-radius: 3px;
            font-size: 0.95rem;
            font-family: inherit;
            background: #fafafa;
            transition: border-color 0.2s;
        }
        input:focus, textarea:focus { outline: none; border-color: #1a1a1a; background: #fff; }
        textarea { resize: vertical; min-height: 100px; }

        .tab-row {
            display: flex;
            border: 1.5px solid #ccc;
            border-radius: 3px;
            overflow: hidden;
            margin-bottom: 0;
        }
        .tab-btn {
            flex: 1;
            padding: 10px;
            background: #fafafa;
            border: none;
            border-right: 1px solid #ccc;
            font-family: inherit;
            font-size: 0.85rem;
            cursor: pointer;
            transition: background 0.2s;
        }
        .tab-btn:last-child { border-right: none; }
        .tab-btn.active { background: #1a1a1a; color: #f4f1ec; }
        .tab-content { display: none; margin-top: 10px; }
        .tab-content.active { display: block; }

        .upload-area {
            border: 2px dashed #ccc;
            border-radius: 3px;
            padding: 24px;
            text-align: center;
            cursor: pointer;
            background: #fafafa;
            position: relative;
            transition: border-color 0.2s, background 0.2s;
        }
        .upload-area:hover, .upload-area.dragover { border-color: #1a1a1a; background: #f0ede8; }
        .upload-area input[type="file"] {
            position: absolute; inset: 0; opacity: 0; cursor: pointer; width: 100%; height: 100%;
        }
        .upload-area .icon { font-size: 2rem; margin-bottom: 8px; }
        .upload-area p { font-size: 0.85rem; color: #888; }
        .upload-area .filename { font-size: 0.85rem; color: #1a1a1a; font-weight: bold; margin-top: 6px; }

        #imagePreview, #urlPreview {
            margin-top: 10px; max-width: 100%; max-height: 180px;
            border-radius: 3px; display: none; border: 1px solid #ddd; object-fit: cover; width: 100%;
        }
        .error { color: #c0392b; font-size: 0.82rem; margin-top: 4px; }

        button[type="submit"] {
            margin-top: 28px; width: 100%; padding: 14px;
            background: #1a1a1a; color: #f4f1ec; border: none;
            border-radius: 3px; font-size: 1rem; font-family: inherit;
            cursor: pointer; transition: opacity 0.2s;
        }
        button[type="submit"]:hover { opacity: 0.85; }
        button[type="submit"]:disabled { opacity: 0.5; cursor: not-allowed; }
    </style>
</head>
<body>
    <div class="card">
        <a class="back" href="${pageContext.request.contextPath}/products">← Back to Products</a>
        <h1>Add New Product</h1>

        <form id="productForm" enctype="multipart/form-data">
            <label for="name">Product Name</label>
            <input type="text" id="name" name="name" placeholder="e.g. Foundation" required>
            <div class="error" id="nameError"></div>

            <label for="title">Title / Tagline</label>
            <input type="text" id="title" name="title" placeholder="e.g. Premium Company Foundation" required>
            <div class="error" id="titleError"></div>

            <label for="price">Price ($)</label>
            <input type="number" id="price" name="price" placeholder="e.g. 49.99" step="0.01" min="0.01" required>
            <div class="error" id="priceError"></div>

            <label>Product Image</label>
            <div class="tab-row">
                <button type="button" class="tab-btn active" onclick="switchTab('file')">Upload File</button>
                <button type="button" class="tab-btn" onclick="switchTab('url')">Image URL</button>
            </div>

            <div class="tab-content active" id="tab-file">
                <div class="upload-area" id="uploadArea">
                    <input type="file" id="imageFile" name="imageFile" accept="image/*">
                    <div class="icon">📷</div>
                    <p>Click to upload or drag & drop</p>
                    <p>PNG, JPG, GIF up to 5MB</p>
                    <div class="filename" id="fileName"></div>
                </div>
                <img id="imagePreview" alt="Preview">
            </div>

            <div class="tab-content" id="tab-url">
                <input type="text" id="imageUrl" placeholder="https://example.com/image.jpg">
                <img id="urlPreview" alt="URL Preview">
            </div>
            <div class="error" id="imageUrlError"></div>

            <label for="notes">Notes / Description</label>
            <textarea id="notes" name="notes" placeholder="Additional information about this product..."></textarea>

            <button type="submit" id="submitBtn">Preview & Continue →</button>
        </form>
    </div>

    <script>
        const contextPath = '${pageContext.request.contextPath}';
        let activeTab = 'file';
        let uploadedImageUrl = ''; // set after upload

        function switchTab(tab) {
            activeTab = tab;
            document.querySelectorAll('.tab-btn').forEach((b, i) => {
                b.classList.toggle('active', (i === 0 && tab === 'file') || (i === 1 && tab === 'url'));
            });
            document.getElementById('tab-file').classList.toggle('active', tab === 'file');
            document.getElementById('tab-url').classList.toggle('active', tab === 'url');
        }

        document.getElementById('imageFile').addEventListener('change', function() {
            const file = this.files[0];
            if (file) {
                document.getElementById('fileName').textContent = file.name;
                const reader = new FileReader();
                reader.onload = e => {
                    const p = document.getElementById('imagePreview');
                    p.src = e.target.result;
                    p.style.display = 'block';
                };
                reader.readAsDataURL(file);
            }
        });

        const uploadArea = document.getElementById('uploadArea');
        uploadArea.addEventListener('dragover', e => { e.preventDefault(); uploadArea.classList.add('dragover'); });
        uploadArea.addEventListener('dragleave', () => uploadArea.classList.remove('dragover'));
        uploadArea.addEventListener('drop', e => {
            e.preventDefault();
            uploadArea.classList.remove('dragover');
            const file = e.dataTransfer.files[0];
            if (file && file.type.startsWith('image/')) {
                const input = document.getElementById('imageFile');
                const dt = new DataTransfer();
                dt.items.add(file);
                input.files = dt.files;
                input.dispatchEvent(new Event('change'));
            }
        });

        document.getElementById('imageUrl').addEventListener('input', function() {
            const p = document.getElementById('urlPreview');
            const url = this.value.trim();
            if (url) { p.src = url; p.style.display = 'block'; p.onerror = () => p.style.display = 'none'; }
            else p.style.display = 'none';
        });

        document.getElementById('productForm').addEventListener('submit', async function(e) {
            e.preventDefault();
            ['name','title','price','imageUrl'].forEach(f => {
                const el = document.getElementById(f + 'Error');
                if (el) el.textContent = '';
            });

            const btn = document.getElementById('submitBtn');
            btn.disabled = true;
            btn.textContent = 'Uploading...';

            const name     = document.getElementById('name').value.trim();
            const title    = document.getElementById('title').value.trim();
            const price    = document.getElementById('price').value;
            const notes    = document.getElementById('notes').value.trim();

            // Basic client-side validation
            let hasError = false;
            if (!name)  { document.getElementById('nameError').textContent  = 'Name is required';  hasError = true; }
            if (!title) { document.getElementById('titleError').textContent = 'Title is required'; hasError = true; }
            if (!price || parseFloat(price) <= 0) { document.getElementById('priceError').textContent = 'Price must be > 0'; hasError = true; }
            if (hasError) { btn.disabled = false; btn.textContent = 'Preview & Continue →'; return; }

            let imageUrl = '';

            if (activeTab === 'file') {
                const fileInput = document.getElementById('imageFile');
                if (fileInput.files.length > 0) {
                    // Upload the file first to get the stored URL
                    const formData = new FormData();
                    formData.append('name',      name);
                    formData.append('title',     title);
                    formData.append('price',     price);
                    formData.append('notes',     notes);
                    formData.append('imageFile', fileInput.files[0]);

                    try {
                        const res  = await fetch(contextPath + '/api/products', { method: 'POST', body: formData });
                        const data = await res.json();
                        if (data.status === 'success') {
                            // Product already saved — go straight to product list
                            window.location.href = contextPath + '/products';
                            return;
                        } else if (data.errors) {
                            Object.entries(data.errors).forEach(([field, msg]) => {
                                const el = document.getElementById(field + 'Error');
                                if (el) el.textContent = msg;
                            });
                            btn.disabled = false; btn.textContent = 'Preview & Continue →';
                            return;
                        } else {
                            alert('Error: ' + (data.message || 'Unknown error'));
                            btn.disabled = false; btn.textContent = 'Preview & Continue →';
                            return;
                        }
                    } catch (err) {
                        alert('Upload failed. Please try again.');
                        btn.disabled = false; btn.textContent = 'Preview & Continue →';
                        return;
                    }
                }
                // No file selected — go to summary with no image
            } else {
                imageUrl = document.getElementById('imageUrl').value.trim();
            }

            // Go to summary page (for URL-based or no-image products)
            const params = new URLSearchParams({ name, title, price, imageUrl, notes });
            window.location.href = contextPath + '/products/summary?' + params.toString();
        });
    </script>
</body>
</html>
