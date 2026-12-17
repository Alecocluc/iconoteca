package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EyeClosed: ImageVector
    get() {
        if (_EyeClosed != null) {
            return _EyeClosed!!
        }
        _EyeClosed = ImageVector.Builder(
            name = "EyeClosed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 171.47f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -2f, 0.53f)
                arcToRelative(4f, 4f, 0f, false, true, -3.47f, -2f)
                lineToRelative(-21.15f, -37f)
                arcToRelative(120f, 120f, 0f, false, true, -41.91f, 19.53f)
                lineTo(164f, 191.34f)
                arcToRelative(4f, 4f, 0f, false, true, -3.29f, 4.6f)
                arcToRelative(3.79f, 3.79f, 0f, false, true, -0.67f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -3.94f, -3.34f)
                lineToRelative(-6.41f, -38.5f)
                arcToRelative(128.17f, 128.17f, 0f, false, true, -43.28f, 0f)
                lineTo(100f, 192.66f)
                arcTo(4f, 4f, 0f, false, true, 96f, 196f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -0.67f, -0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -3.29f, -4.6f)
                lineToRelative(6.48f, -38.83f)
                arcTo(120f, 120f, 0f, false, true, 56.62f, 133f)
                lineTo(35.47f, 170f)
                arcTo(4f, 4f, 0f, false, true, 32f, 172f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -2f, -0.53f)
                arcTo(4f, 4f, 0f, false, true, 28.53f, 166f)
                lineToRelative(21.68f, -37.94f)
                arcToRelative(148.24f, 148.24f, 0f, false, true, -21.32f, -21.56f)
                arcToRelative(4f, 4f, 0f, true, true, 6.22f, -5f)
                curveTo(52.25f, 122.71f, 82.29f, 148f, 128f, 148f)
                reflectiveCurveToRelative(75.75f, -25.29f, 92.89f, -46.51f)
                arcToRelative(4f, 4f, 0f, true, true, 6.22f, 5f)
                arcToRelative(148.24f, 148.24f, 0f, false, true, -21.32f, 21.56f)
                lineTo(227.47f, 166f)
                arcTo(4f, 4f, 0f, false, true, 226f, 171.47f)
                close()
            }
        }.build()
        return _EyeClosed!!
    }

@Suppress("ObjectPropertyName")
private var _EyeClosed: ImageVector? = null
