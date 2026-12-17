package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EyeSlash: ImageVector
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
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineToRelative(16f, 17.65f)
                curveTo(20.67f, 88.66f, 5.72f, 121.58f, 5f, 123.13f)
                arcToRelative(12.08f, 12.08f, 0f, false, false, 0f, 9.75f)
                curveToRelative(0.37f, 0.82f, 9.13f, 20.26f, 28.49f, 39.61f)
                curveTo(59.37f, 198.34f, 92f, 212f, 128f, 212f)
                arcToRelative(131.34f, 131.34f, 0f, false, false, 51f, -10f)
                lineToRelative(20.09f, 22.1f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(128f, 188f)
                curveToRelative(-29.59f, 0f, -55.47f, -10.73f, -76.91f, -31.88f)
                arcTo(130.69f, 130.69f, 0f, false, true, 29.52f, 128f)
                curveToRelative(5.27f, -9.31f, 18.79f, -29.9f, 42f, -44.29f)
                lineToRelative(90.09f, 99.11f)
                arcTo(109.33f, 109.33f, 0f, false, true, 128f, 188f)
                close()
                moveToRelative(123f, -55.12f)
                curveToRelative(-0.36f, 0.81f, -9f, 20f, -28f, 39.16f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -16.9f)
                arcTo(130.48f, 130.48f, 0f, false, false, 226.48f, 128f)
                arcToRelative(130.36f, 130.36f, 0f, false, false, -21.57f, -28.12f)
                curveTo(183.46f, 78.73f, 157.59f, 68f, 128f, 68f)
                curveToRelative(-3.35f, 0f, -6.7f, 0.14f, -10f, 0.42f)
                arcToRelative(12f, 12f, 0f, true, true, -2f, -23.91f)
                curveToRelative(3.93f, -0.34f, 8f, -0.51f, 12f, -0.51f)
                curveToRelative(36f, 0f, 68.63f, 13.67f, 94.49f, 39.52f)
                curveToRelative(19.35f, 19.35f, 28.11f, 38.8f, 28.48f, 39.61f)
                arcTo(12.08f, 12.08f, 0f, false, true, 251f, 132.88f)
                close()
            }
        }.build()
        return _EyeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EyeSlash: ImageVector? = null
