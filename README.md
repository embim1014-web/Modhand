# Bent First Person Arm (Forge 1.20.1)

Mod chỉnh góc cánh tay góc nhìn thứ nhất gập chúc xuống giống tính năng của Quark 1.12.2 dành cho Minecraft Forge 1.20.1 (chỉ hoạt động ở Client, không cần cài trên Server).

## Yêu cầu
- Java 17 (JDK 17)
- Minecraft Forge 1.20.1 (47.x)

## Cách build file .jar
1. Giải nén thư mục này và mở Terminal / CMD tại thư mục gốc (`bentarm-1.20.1-forge`).
2. Chạy lệnh `gradle build` (hoặc mở thư mục bằng IntelliJ IDEA và chạy task Gradle `build`).
3. Lấy file `bentarm-1.0.0.jar` trong `build/libs/` và chép vào thư mục `.minecraft/mods/`.

## Tinh chỉnh góc nghiêng
Mở `src/main/java/com/ryumc/bentarm/BentArmMod.java` và sửa các thông số trong `applyQuarkStyleArmPose`:
- `Axis.XP.rotationDegrees(32.0f)`: Tăng số này để tay chúc xuống sâu hơn, giảm để bớt chúc.
- `poseStack.translate(-0.07 * side, -0.08, -0.03)`: Chỉnh độ lệch trái/phải, cao/thấp, gần/xa.
