package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 40f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 40f)
                close()
                moveToRelative(108.49f, 99.51f)
                lineTo(167.17f, 88.13f)
                arcToRelative(24f, 24f, 0f, false, false, -18f, -8.13f)
                horizontalLineTo(106.83f)
                arcToRelative(24f, 24f, 0f, false, false, -18f, 8.13f)
                lineTo(43.51f, 139.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(96f, 128f)
                lineTo(73.13f, 214.93f)
                arcToRelative(12f, 12f, 0f, false, false, 21.75f, 10.14f)
                lineTo(128f, 168f)
                lineToRelative(33.12f, 57.07f)
                arcToRelative(12f, 12f, 0f, false, false, 21.75f, -10.14f)
                lineTo(160f, 128f)
                lineToRelative(35.51f, 28.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 40f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 160f, 40f)
                close()
                moveTo(128f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 56f)
                close()
                moveToRelative(90.34f, 78.05f)
                lineTo(173.17f, 82.83f)
                arcToRelative(32f, 32f, 0f, false, false, -24f, -10.83f)
                horizontalLineTo(106.83f)
                arcToRelative(32f, 32f, 0f, false, false, -24f, 10.83f)
                lineTo(37.66f, 134.05f)
                arcToRelative(20f, 20f, 0f, false, false, 28.13f, 28.43f)
                lineToRelative(16.3f, -13.08f)
                lineTo(65.55f, 212.28f)
                arcTo(20f, 20f, 0f, false, false, 102f, 228.8f)
                lineToRelative(26f, -44.87f)
                lineToRelative(26f, 44.87f)
                arcToRelative(20f, 20f, 0f, false, false, 36.41f, -16.52f)
                lineTo(173.91f, 149.4f)
                lineToRelative(16.3f, 13.08f)
                arcToRelative(20f, 20f, 0f, false, false, 28.13f, -28.43f)
                close()
                moveToRelative(-11.51f, 16.77f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                curveToRelative(-0.21f, -0.2f, -0.42f, -0.4f, -0.65f, -0.58f)
                lineTo(165f, 121.76f)
                arcTo(8f, 8f, 0f, false, false, 152.26f, 130f)
                lineTo(175.14f, 217f)
                arcToRelative(7.72f, 7.72f, 0f, false, false, 0.48f, 1.35f)
                arcToRelative(4f, 4f, 0f, true, true, -7.25f, 3.38f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -0.33f, -0.63f)
                lineTo(134.92f, 164f)
                arcToRelative(8f, 8f, 0f, false, false, -13.84f, 0f)
                lineTo(88f, 221.05f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -0.33f, 0.63f)
                arcToRelative(4f, 4f, 0f, false, true, -2.26f, 2.07f)
                arcToRelative(4f, 4f, 0f, false, true, -5f, -5.45f)
                arcToRelative(7.72f, 7.72f, 0f, false, false, 0.48f, -1.35f)
                lineTo(103.74f, 130f)
                arcTo(8f, 8f, 0f, false, false, 91f, 121.76f)
                lineTo(55.48f, 150.24f)
                curveToRelative(-0.23f, 0.18f, -0.44f, 0.38f, -0.65f, 0.58f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.65f)
                curveToRelative(0.12f, -0.12f, 0.23f, -0.24f, 0.34f, -0.37f)
                lineTo(94.83f, 93.41f)
                arcToRelative(16f, 16f, 0f, false, true, 12f, -5.41f)
                horizontalLineToRelative(42.34f)
                arcToRelative(16f, 16f, 0f, false, true, 12f, 5.41f)
                lineToRelative(45.32f, 51.39f)
                curveToRelative(0.11f, 0.13f, 0.22f, 0.25f, 0.34f, 0.37f)
                arcTo(4f, 4f, 0f, false, true, 206.83f, 150.82f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
