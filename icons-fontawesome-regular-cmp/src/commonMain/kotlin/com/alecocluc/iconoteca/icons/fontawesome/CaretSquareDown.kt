package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CaretSquareDown: ImageVector
    get() {
        if (_CaretSquareDown != null) {
            return _CaretSquareDown!!
        }
        _CaretSquareDown = ImageVector.Builder(
            name = "CaretSquareDown",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 432f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(64f, 80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(320f, 0f)
                close()
                moveToRelative(64f, -16f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                close()
                moveTo(224f, 352f)
                curveToRelative(-6.7f, 0f, -13f, -2.8f, -17.6f, -7.7f)
                lineToRelative(-104f, -112f)
                curveToRelative(-6.5f, -7f, -8.2f, -17.2f, -4.4f, -25.9f)
                reflectiveCurveTo(110.5f, 192f, 120f, 192f)
                lineToRelative(208f, 0f)
                curveToRelative(9.5f, 0f, 18.2f, 5.7f, 22f, 14.4f)
                reflectiveCurveToRelative(2.1f, 18.9f, -4.4f, 25.9f)
                lineToRelative(-104f, 112f)
                curveToRelative(-4.5f, 4.9f, -10.9f, 7.7f, -17.6f, 7.7f)
                close()
            }
        }.build()
        return _CaretSquareDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretSquareDown: ImageVector? = null
