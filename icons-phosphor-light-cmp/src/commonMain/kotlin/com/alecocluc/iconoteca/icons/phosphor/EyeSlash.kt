package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EyeSlash: ImageVector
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
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(64.44f, 67f)
                curveToRelative(-37.28f, 21.9f, -53.23f, 57f, -53.92f, 58.57f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 4.88f)
                curveToRelative(0.34f, 0.77f, 8.66f, 19.22f, 27.24f, 37.8f)
                curveTo(55f, 185.47f, 84.62f, 206f, 128f, 206f)
                arcToRelative(124.91f, 124.91f, 0f, false, false, 52.57f, -11.25f)
                lineToRelative(23f, 25.29f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveToRelative(48.62f, 71.32f)
                lineToRelative(45f, 49.52f)
                arcToRelative(34f, 34f, 0f, false, true, -45f, -49.52f)
                close()
                moveTo(128f, 194f)
                curveToRelative(-31.38f, 0f, -58.78f, -11.42f, -81.45f, -33.93f)
                arcTo(134.57f, 134.57f, 0f, false, true, 22.69f, 128f)
                curveToRelative(4.29f, -8.2f, 20.1f, -35.18f, 50f, -51.91f)
                lineTo(92.89f, 98.3f)
                arcToRelative(46f, 46f, 0f, false, false, 61.35f, 67.48f)
                lineToRelative(17.81f, 19.6f)
                arcTo(113.47f, 113.47f, 0f, false, true, 128f, 194f)
                close()
                moveToRelative(6.4f, -99.4f)
                arcToRelative(6f, 6f, 0f, false, true, 2.25f, -11.79f)
                arcToRelative(46.17f, 46.17f, 0f, false, true, 37.15f, 40.87f)
                arcToRelative(6f, 6f, 0f, false, true, -5.42f, 6.53f)
                lineToRelative(-0.56f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -5.45f)
                arcTo(34.1f, 34.1f, 0f, false, false, 134.4f, 94.6f)
                close()
                moveToRelative(111.08f, 35.85f)
                curveToRelative(-0.41f, 0.92f, -10.37f, 23f, -32.86f, 43.12f)
                arcToRelative(6f, 6f, 0f, true, true, -8f, -8.94f)
                arcTo(134.07f, 134.07f, 0f, false, false, 233.31f, 128f)
                arcToRelative(134.67f, 134.67f, 0f, false, false, -23.86f, -32.07f)
                curveTo(186.78f, 73.42f, 159.38f, 62f, 128f, 62f)
                arcToRelative(120.19f, 120.19f, 0f, false, false, -19.69f, 1.6f)
                arcToRelative(6f, 6f, 0f, true, true, -2f, -11.83f)
                arcTo(131.12f, 131.12f, 0f, false, true, 128f, 50f)
                curveToRelative(43.38f, 0f, 73f, 20.54f, 90.24f, 37.76f)
                curveToRelative(18.58f, 18.58f, 26.9f, 37f, 27.24f, 37.81f)
                arcTo(6f, 6f, 0f, false, true, 245.48f, 130.45f)
                close()
            }
        }.build()
        return _EyeSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EyeSlash: ImageVector? = null
