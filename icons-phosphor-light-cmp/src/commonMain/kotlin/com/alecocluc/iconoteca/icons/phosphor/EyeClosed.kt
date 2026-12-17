package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EyeClosed: ImageVector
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
                moveTo(229.21f, 165f)
                arcToRelative(6f, 6f, 0f, false, true, -10.42f, 6f)
                lineToRelative(-20f, -35.08f)
                arcToRelative(122f, 122f, 0f, false, true, -39f, 18.09f)
                lineToRelative(6.17f, 37f)
                arcToRelative(6f, 6f, 0f, false, true, -4.93f, 6.91f)
                arcToRelative(6.85f, 6.85f, 0f, false, true, -1f, 0.08f)
                arcToRelative(6f, 6f, 0f, false, true, -5.91f, -5f)
                lineTo(148f, 156.44f)
                arcToRelative(128.86f, 128.86f, 0f, false, true, -40f, 0f)
                lineTo(101.92f, 193f)
                arcTo(6f, 6f, 0f, false, true, 96f, 198f)
                arcToRelative(6.85f, 6.85f, 0f, false, true, -1f, -0.08f)
                arcTo(6f, 6f, 0f, false, true, 90.08f, 191f)
                lineToRelative(6.17f, -37f)
                arcToRelative(122f, 122f, 0f, false, true, -39f, -18.09f)
                lineTo(37.21f, 171f)
                arcToRelative(6f, 6f, 0f, true, true, -10.42f, -6f)
                lineToRelative(20.85f, -36.48f)
                arcToRelative(152f, 152f, 0f, false, true, -20.31f, -20.77f)
                arcToRelative(6f, 6f, 0f, false, true, 9.34f, -7.54f)
                curveTo(53.54f, 121.11f, 83.07f, 146f, 128f, 146f)
                reflectiveCurveToRelative(74.46f, -24.89f, 91.33f, -45.77f)
                arcToRelative(6f, 6f, 0f, false, true, 9.34f, 7.54f)
                arcToRelative(152f, 152f, 0f, false, true, -20.31f, 20.77f)
                close()
            }
        }.build()
        return _EyeClosed!!
    }

@Suppress("ObjectPropertyName")
private var _EyeClosed: ImageVector? = null
