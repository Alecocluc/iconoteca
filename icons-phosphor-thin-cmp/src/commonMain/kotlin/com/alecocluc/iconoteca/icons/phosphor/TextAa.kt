package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextAa: ImageVector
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
                moveTo(83.62f, 54.3f)
                arcToRelative(4f, 4f, 0f, false, false, -7.24f, 0f)
                lineToRelative(-64f, 136f)
                arcToRelative(4f, 4f, 0f, false, false, 7.24f, 3.4f)
                lineTo(37.36f, 156f)
                horizontalLineToRelative(85.28f)
                lineToRelative(17.74f, 37.7f)
                arcToRelative(4f, 4f, 0f, true, false, 7.24f, -3.4f)
                close()
                moveTo(41.13f, 148f)
                lineTo(80f, 65.39f)
                lineTo(118.87f, 148f)
                close()
                moveTo(200f, 100f)
                curveToRelative(-11.67f, 0f, -20.69f, 3.08f, -26.82f, 9.16f)
                arcToRelative(4f, 4f, 0f, true, false, 5.64f, 5.68f)
                curveToRelative(4.57f, -4.54f, 11.7f, -6.84f, 21.18f, -6.84f)
                curveToRelative(15.44f, 0f, 28f, 10.77f, 28f, 24f)
                verticalLineToRelative(11.92f)
                arcTo(37.78f, 37.78f, 0f, false, false, 200f, 132f)
                curveToRelative(-19.85f, 0f, -36f, 14.35f, -36f, 32f)
                reflectiveCurveToRelative(16.15f, 32f, 36f, 32f)
                arcToRelative(37.78f, 37.78f, 0f, false, false, 28f, -11.92f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(132f)
                curveTo(236f, 114.36f, 219.85f, 100f, 200f, 100f)
                close()
                moveToRelative(0f, 88f)
                curveToRelative(-15.44f, 0f, -28f, -10.77f, -28f, -24f)
                reflectiveCurveToRelative(12.56f, -24f, 28f, -24f)
                reflectiveCurveToRelative(28f, 10.77f, 28f, 24f)
                reflectiveCurveTo(215.44f, 188f, 200f, 188f)
                close()
            }
        }.build()
        return _TextAa!!
    }

@Suppress("ObjectPropertyName")
private var _TextAa: ImageVector? = null
