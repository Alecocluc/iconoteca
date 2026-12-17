package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextAa: ImageVector
    get() {
        if (_TextAa != null) {
            return _TextAa!!
        }
        _TextAa = ImageVector.Builder(
            name = "TextAa",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90.86f, 50.89f)
                arcToRelative(12f, 12f, 0f, false, false, -21.72f, 0f)
                lineToRelative(-64f, 136f)
                arcToRelative(12f, 12f, 0f, false, false, 21.71f, 10.22f)
                lineTo(42.44f, 164f)
                horizontalLineToRelative(75.12f)
                lineToRelative(15.58f, 33.11f)
                arcToRelative(12f, 12f, 0f, false, false, 21.72f, -10.22f)
                close()
                moveTo(53.74f, 140f)
                lineTo(80f, 84.18f)
                lineTo(106.27f, 140f)
                close()
                moveTo(200f, 92f)
                curveToRelative(-13.85f, 0f, -24.77f, 3.86f, -32.45f, 11.48f)
                arcToRelative(12f, 12f, 0f, true, false, 16.9f, 17f)
                curveToRelative(3f, -3f, 8.26f, -4.52f, 15.55f, -4.52f)
                curveToRelative(9.34f, 0f, 17.19f, 5.16f, 19.37f, 12.1f)
                arcTo(47.32f, 47.32f, 0f, false, false, 200f, 124f)
                curveToRelative(-24.26f, 0f, -44f, 17.94f, -44f, 40f)
                reflectiveCurveToRelative(19.74f, 40f, 44f, 40f)
                arcToRelative(47.18f, 47.18f, 0f, false, false, 22f, -5.38f)
                arcTo(12f, 12f, 0f, false, false, 244f, 192f)
                verticalLineTo(132f)
                curveTo(244f, 109.94f, 224.26f, 92f, 200f, 92f)
                close()
                moveToRelative(0f, 88f)
                curveToRelative(-11f, 0f, -20f, -7.18f, -20f, -16f)
                reflectiveCurveToRelative(9f, -16f, 20f, -16f)
                reflectiveCurveToRelative(20f, 7.18f, 20f, 16f)
                reflectiveCurveTo(211f, 180f, 200f, 180f)
                close()
            }
        }.build()
        return _TextAa!!
    }

@Suppress("ObjectPropertyName")
private var _TextAa: ImageVector? = null
