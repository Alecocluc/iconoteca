package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.EyeSlash: ImageVector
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
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(61.32f, 66.55f)
                curveTo(25f, 88.84f, 9.38f, 123.2f, 8.69f, 124.76f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 6.5f)
                curveToRelative(0.35f, 0.79f, 8.82f, 19.57f, 27.65f, 38.4f)
                curveTo(61.43f, 194.74f, 93.12f, 208f, 128f, 208f)
                arcToRelative(127.11f, 127.11f, 0f, false, false, 52.07f, -10.83f)
                lineToRelative(22f, 24.21f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(89f, 121.69f)
                arcToRelative(32f, 32f, 0f, false, true, -41.67f, -45.85f)
                close()
                moveToRelative(104.39f, -25.05f)
                curveToRelative(-0.42f, 0.94f, -10.55f, 23.37f, -33.36f, 43.8f)
                arcToRelative(8f, 8f, 0f, false, true, -11.26f, -0.57f)
                lineTo(101.4f, 63.07f)
                arcTo(8f, 8f, 0f, false, true, 106f, 49.79f)
                arcTo(134f, 134f, 0f, false, true, 128f, 48f)
                curveToRelative(34.88f, 0f, 66.57f, 13.26f, 91.66f, 38.35f)
                curveToRelative(18.83f, 18.83f, 27.3f, 37.62f, 27.65f, 38.41f)
                arcTo(8f, 8f, 0f, false, true, 247.31f, 131.26f)
                close()
            }
        }.build()
        return _EyeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EyeSlash: ImageVector? = null
