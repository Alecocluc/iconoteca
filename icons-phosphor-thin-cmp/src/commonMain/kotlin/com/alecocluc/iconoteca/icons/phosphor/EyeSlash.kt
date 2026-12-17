package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EyeSlash: ImageVector
    get() {
        if (_EyeSlash != null) {
            return _EyeSlash!!
        }
        _EyeSlash = ImageVector.Builder(
            name = "EyeSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(67.59f, 67.5f)
                curveTo(29.34f, 89f, 13f, 124.81f, 12.34f, 126.38f)
                arcToRelative(4.08f, 4.08f, 0f, false, false, 0f, 3.25f)
                curveToRelative(0.34f, 0.77f, 8.52f, 18.89f, 26.83f, 37.2f)
                curveToRelative(17f, 17f, 46.14f, 37.17f, 88.83f, 37.17f)
                arcToRelative(122.59f, 122.59f, 0f, false, false, 53.06f, -11.69f)
                lineToRelative(24f, 26.38f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(149.1f, 157.16f)
                arcTo(36f, 36f, 0f, false, true, 101f, 104.22f)
                close()
                moveTo(128f, 196f)
                curveToRelative(-32f, 0f, -59.89f, -11.65f, -83f, -34.62f)
                arcTo(135.81f, 135.81f, 0f, false, true, 20.44f, 128f)
                curveToRelative(3.65f, -7.23f, 20.09f, -36.81f, 52.68f, -54.43f)
                lineToRelative(22.45f, 24.7f)
                arcToRelative(44f, 44f, 0f, false, false, 59f, 64.83f)
                lineToRelative(20.89f, 23f)
                arcTo(114.94f, 114.94f, 0f, false, true, 128f, 196f)
                close()
                moveToRelative(6.78f, -103.36f)
                arcToRelative(4f, 4f, 0f, false, true, 1.49f, -7.86f)
                arcToRelative(44.15f, 44.15f, 0f, false, true, 35.54f, 39.09f)
                arcToRelative(4f, 4f, 0f, false, true, -3.61f, 4.35f)
                lineToRelative(-0.38f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -3.63f)
                arcTo(36.1f, 36.1f, 0f, false, false, 134.78f, 92.64f)
                close()
                moveToRelative(108.88f, 37f)
                curveToRelative(-0.41f, 0.91f, -10.2f, 22.58f, -32.38f, 42.45f)
                arcToRelative(4f, 4f, 0f, false, true, -2.67f, 1f)
                arcToRelative(4f, 4f, 0f, false, true, -2.67f, -7f)
                arcTo(136.71f, 136.71f, 0f, false, false, 235.56f, 128f)
                arcTo(136.07f, 136.07f, 0f, false, false, 211f, 94.62f)
                curveTo(187.89f, 71.65f, 160f, 60f, 128f, 60f)
                arcToRelative(122f, 122f, 0f, false, false, -20f, 1.63f)
                arcToRelative(4f, 4f, 0f, false, true, -1.32f, -7.89f)
                arcTo(129.3f, 129.3f, 0f, false, true, 128f, 52f)
                curveToRelative(42.7f, 0f, 71.87f, 20.22f, 88.83f, 37.18f)
                curveToRelative(18.31f, 18.31f, 26.49f, 36.44f, 26.83f, 37.2f)
                arcTo(4.08f, 4.08f, 0f, false, true, 243.66f, 129.63f)
                close()
            }
        }.build()
        return _EyeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EyeSlash: ImageVector? = null
