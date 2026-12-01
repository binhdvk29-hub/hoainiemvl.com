# Hoài Niệm VL (`hoainiemvl.com`) — Android Multi-Tab Client

Ứng dụng Android Kotlin + Jetpack Compose quản lý 1–8 tab WebView độc lập cho `https://hoainiemvl.com`, kế thừa toàn bộ nền tảng lõi v5.5.3:
- Kiến trúc lai Kotlin/Compose (`GameTabManager.kt`, `GameWebViewContainer.kt`, `ui/components/`) + JavaScript DOM bridge (`GameAutoPilot.kt`, `GameScriptInjector.kt`)
- Giữ ưu tiên `RENDERER_PRIORITY_IMPORTANT`, nhịp `a.tick()` chủ động mỗi 25s, tự xả kẹt `A.busy` sau 55s & tự khôi phục tab ngầm
- Chạy ẩn `__vlm-stealth` & tự thu gọn sau 12s không chạm màn hình
- Giao diện 3D kính mờ xuyên thau siêu nhẹ (ngọc bích – vàng kim) với `JxButton3D` vẽ 1 lớp `drawBehind`
- Tự kiểm tra và cài đặt cập nhật trực tiếp trong app qua GitHub Releases (`binhdvk29-hub/hoainiemvl.com`)

## Cấu hình GitHub Actions để build & phát hành APK

Repository cần 3 Secrets trong **Settings → Secrets and variables → Actions**:
- `KEYSTORE_BASE64`: Nội dung file `.jks` mã hóa Base64
- `STORE_PASSWORD`: Mật khẩu keystore
- `KEY_PASSWORD`: Mật khẩu alias `upload`

Mỗi lần tăng `versionCode` & `versionName` trong `app/build.gradle.kts` và push lên `main`, workflow `.github/workflows/main.yml` sẽ tự build APK Release đã ký và phát hành tag `v<versionName>` để người dùng bấm cập nhật trực tiếp trong app.
