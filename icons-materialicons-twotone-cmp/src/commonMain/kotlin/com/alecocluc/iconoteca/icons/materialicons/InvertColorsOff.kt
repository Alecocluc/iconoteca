package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.InvertColorsOff: ImageVector
    get() {
        if (_InvertColorsOff != null) {
            return _InvertColorsOff!!
        }
        _InvertColorsOff = ImageVector.Builder(
            name = "InvertColorsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 14.83f)
                verticalLineTo(19f)
                curveToRelative(-3.31f, 0f, -6f, -2.63f, -6f, -5.87f)
                curveToRelative(0f, -1.19f, 0.36f, -2.32f, 1.02f, -3.28f)
                lineTo(12f, 14.83f)
                close()
                moveToRelative(0f, -10.02f)
                verticalLineToRelative(4.37f)
                lineToRelative(-2.2f, -2.2f)
                lineTo(12f, 4.81f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(4.2f, 4.2f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, -1.6f, 4.7f)
                curveTo(4f, 17.48f, 7.58f, 21f, 12f, 21f)
                curveToRelative(1.75f, 0f, 3.36f, -0.56f, 4.67f, -1.5f)
                lineToRelative(3.1f, 3.1f)
                lineToRelative(1.42f, -1.41f)
                close()
                moveTo(12f, 19f)
                curveToRelative(-3.31f, 0f, -6f, -2.63f, -6f, -5.87f)
                curveToRelative(0f, -1.19f, 0.36f, -2.32f, 1.02f, -3.28f)
                lineTo(12f, 14.83f)
                verticalLineTo(19f)
                close()
                moveTo(8.38f, 5.56f)
                lineTo(12f, 2f)
                lineToRelative(5.65f, 5.56f)
                curveTo(19.1f, 8.99f, 20f, 10.96f, 20f, 13.13f)
                curveToRelative(0f, 1.18f, -0.27f, 2.29f, -0.74f, 3.3f)
                lineTo(12f, 9.17f)
                verticalLineTo(4.81f)
                lineTo(9.8f, 6.97f)
                lineTo(8.38f, 5.56f)
                close()
            }
        }.build()
        return _InvertColorsOff!!
    }

@Suppress("ObjectPropertyName")
private var _InvertColorsOff: ImageVector? = null
