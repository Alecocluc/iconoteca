package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.XingSquare: ImageVector
    get() {
        if (_XingSquare != null) {
            return _XingSquare!!
        }
        _XingSquare = ImageVector.Builder(
            name = "XingSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(93.8f, 320.2f)
                curveToRelative(-5.5f, 0f, -8.7f, -5.3f, -6f, -10.3f)
                lineToRelative(49.3f, -86.7f)
                curveToRelative(0.1f, 0f, 0.1f, -0.1f, 0f, -0.2f)
                lineToRelative(-31.4f, -54f)
                curveToRelative(-3f, -5.6f, 0.2f, -10.1f, 6f, -10.1f)
                lineToRelative(46.6f, 0f)
                curveToRelative(5.2f, 0f, 9.5f, 2.9f, 12.9f, 8.7f)
                lineToRelative(31.9f, 55.3f)
                curveToRelative(-1.3f, 2.3f, -18f, 31.7f, -50.1f, 88.2f)
                curveToRelative(-3.5f, 6.2f, -7.7f, 9.1f, -12.6f, 9.1f)
                lineToRelative(-46.6f, 0f)
                close()
                moveToRelative(163.5f, -33.4f)
                lineToRelative(0f, 0.2f)
                lineToRelative(65.5f, 119f)
                curveToRelative(2.8f, 5.1f, 0.1f, 10.1f, -6f, 10.1f)
                lineToRelative(-46.6f, 0f)
                curveToRelative(-5.5f, 0f, -9.7f, -2.9f, -12.9f, -8.7f)
                lineToRelative(-66f, -120.3f)
                curveToRelative(1.8f, -3.2f, 22.9f, -40.4f, 63.3f, -111.6f)
                curveToRelative(11.7f, -20.7f, 25.1f, -44.3f, 40.1f, -70.8f)
                curveToRelative(3.3f, -5.8f, 7.4f, -8.7f, 12.5f, -8.7f)
                lineToRelative(46.9f, 0f)
                curveToRelative(5.7f, -0.1f, 8.8f, 4.7f, 6f, 10f)
                lineTo(257.3f, 286.8f)
                close()
            }
        }.build()
        return _XingSquare!!
    }

@Suppress("ObjectPropertyName")
private var _XingSquare: ImageVector? = null
