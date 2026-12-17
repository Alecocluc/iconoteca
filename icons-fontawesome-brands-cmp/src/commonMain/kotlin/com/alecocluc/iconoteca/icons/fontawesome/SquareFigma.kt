package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareFigma: ImageVector
    get() {
        if (_SquareFigma != null) {
            return _SquareFigma!!
        }
        _SquareFigma = ImageVector.Builder(
            name = "SquareFigma",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                close()
                moveTo(173.7f, 96f)
                curveToRelative(-33f, 0f, -59.8f, 26.8f, -59.8f, 59.8f)
                curveToRelative(0f, 21f, 10.8f, 39.4f, 27.2f, 50.1f)
                curveToRelative(-16.4f, 10.7f, -27.2f, 29.1f, -27.2f, 50.1f)
                reflectiveCurveToRelative(10.8f, 39.5f, 27.2f, 50.1f)
                curveToRelative(-16.4f, 10.7f, -27.2f, 29.1f, -27.2f, 50.1f)
                curveToRelative(0f, 33.1f, 27.1f, 59.8f, 60.1f, 59.8f)
                curveToRelative(33.2f, 0f, 60.6f, -26.9f, 60.6f, -60.3f)
                lineToRelative(0f, -55.7f)
                curveToRelative(10.6f, 9.8f, 24.8f, 15.8f, 40.4f, 15.8f)
                lineToRelative(1.1f, 0f)
                curveToRelative(33f, 0f, 59.8f, -26.8f, 59.8f, -59.8f)
                curveToRelative(0f, -21f, -10.8f, -39.5f, -27.2f, -50.1f)
                curveToRelative(16.4f, -10.7f, 27.2f, -29.1f, 27.2f, -50.1f)
                curveToRelative(0f, -33f, -26.8f, -59.8f, -59.8f, -59.8f)
                lineTo(173.7f, 96f)
                close()
                moveToRelative(41.6f, 219.8f)
                lineToRelative(0f, 39.9f)
                curveToRelative(0f, 22.6f, -18.6f, 41f, -41.3f, 41f)
                curveToRelative(-22.4f, 0f, -40.7f, -18.2f, -40.7f, -40.5f)
                curveToRelative(0f, -22.3f, 18.1f, -40.4f, 40.3f, -40.4f)
                lineToRelative(41.7f, 0f)
                close()
                moveToRelative(0f, -100.3f)
                lineToRelative(0f, 80.9f)
                lineToRelative(-41.7f, 0f)
                curveToRelative(-22.3f, -0.1f, -40.3f, -18.2f, -40.3f, -40.5f)
                curveToRelative(0f, -22.3f, 18.1f, -40.5f, 40.5f, -40.5f)
                lineToRelative(41.6f, 0f)
                close()
                moveToRelative(60.8f, 0f)
                curveToRelative(22.3f, 0f, 40.5f, 18.1f, 40.5f, 40.5f)
                reflectiveCurveToRelative(-18.1f, 40.5f, -40.5f, 40.5f)
                lineToRelative(-1.1f, 0f)
                curveToRelative(-22.3f, 0f, -40.4f, -18.1f, -40.4f, -40.5f)
                reflectiveCurveToRelative(18.1f, -40.5f, 40.4f, -40.5f)
                lineToRelative(1.1f, 0f)
                close()
                moveToRelative(-60.8f, -19.3f)
                lineToRelative(-41.6f, 0f)
                curveToRelative(-22.3f, 0f, -40.5f, -18.1f, -40.5f, -40.4f)
                reflectiveCurveToRelative(18.1f, -40.5f, 40.5f, -40.5f)
                lineToRelative(41.6f, 0f)
                lineToRelative(0f, 80.9f)
                close()
                moveToRelative(60.8f, -80.9f)
                curveToRelative(22.3f, 0f, 40.5f, 18.1f, 40.5f, 40.5f)
                reflectiveCurveToRelative(-18.1f, 40.4f, -40.5f, 40.4f)
                lineToRelative(-41.5f, 0f)
                lineToRelative(0f, -80.9f)
                lineToRelative(41.5f, 0f)
                close()
            }
        }.build()
        return _SquareFigma!!
    }

@Suppress("ObjectPropertyName")
private var _SquareFigma: ImageVector? = null
